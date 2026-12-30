package ee.forgr.capacitor.social.login;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.Shadows;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowActivity;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28)
public class LoginWebViewChromeTest {

    @Test
    public void edgeToEdgeIsOnlyEnforcedOnAndroid15WithTargetSdk35() {
        assertTrue(LoginWebViewChrome.isEdgeToEdgeEnforced(35, 35));
        assertTrue(LoginWebViewChrome.isEdgeToEdgeEnforced(36, 36));
        assertFalse(LoginWebViewChrome.isEdgeToEdgeEnforced(35, 34));
        assertFalse(LoginWebViewChrome.isEdgeToEdgeEnforced(34, 35));
    }

    @Test
    public void oauth2ActivityShowsLoadingIndicatorUntilPageIsRevealed() {
        Activity activity = start(OAuth2LoginActivity.class);
        FrameLayout container = contentContainer(activity);
        WebView webView = find(container, WebView.class);
        ProgressBar progressBar = find(container, ProgressBar.class);

        assertEquals(View.INVISIBLE, webView.getVisibility());
        assertEquals(View.VISIBLE, progressBar.getVisibility());
        assertNotNull(progressBar.getContentDescription());
        assertEquals(LoginWebViewChrome.LIGHT_BACKGROUND, ((ColorDrawable) container.getBackground()).getColor());
    }

    @Test
    @Config(qualifiers = "night")
    public void loadingBackgroundFollowsDarkMode() {
        Activity activity = start(TwitterLoginActivity.class);
        FrameLayout container = contentContainer(activity);

        assertEquals(LoginWebViewChrome.DARK_BACKGROUND, ((ColorDrawable) container.getBackground()).getColor());
    }

    @Test
    @Config(sdk = 35)
    public void launchesWithEnforcedEdgeToEdgeAndPadsForSystemBars() {
        RuntimeEnvironment.getApplication().getApplicationInfo().targetSdkVersion = 35;
        Activity activity = start(OAuth2LoginActivity.class);
        assertTrue(
            LoginWebViewChrome.isEdgeToEdgeEnforced(android.os.Build.VERSION.SDK_INT, activity.getApplicationInfo().targetSdkVersion)
        );
        FrameLayout container = contentContainer(activity);

        android.graphics.Insets bars = android.graphics.Insets.of(0, 48, 0, 32);
        android.view.WindowInsets insets = new android.view.WindowInsets.Builder()
            .setInsets(android.view.WindowInsets.Type.systemBars(), bars)
            .build();
        container.dispatchApplyWindowInsets(insets);

        assertEquals(48, container.getPaddingTop());
        assertEquals(32, container.getPaddingBottom());
    }

    @Test
    public void oauth2BackCancelsLoginAsUserCancelled() {
        Activity activity = start(OAuth2LoginActivity.class);

        activity.onBackPressed();

        assertCancelledByUser(activity, OAuth2LoginActivity.EXTRA_USER_CANCELLED);
    }

    @Test
    public void twitterBackCancelsLoginAsUserCancelled() {
        Activity activity = start(TwitterLoginActivity.class);

        activity.onBackPressed();

        assertCancelledByUser(activity, TwitterLoginActivity.EXTRA_USER_CANCELLED);
    }

    @Test
    public void loginActivitiesDeclareFoldAndResizeConfigChanges() throws PackageManager.NameNotFoundException {
        int required =
            ActivityInfo.CONFIG_ORIENTATION |
            ActivityInfo.CONFIG_SCREEN_SIZE |
            ActivityInfo.CONFIG_SMALLEST_SCREEN_SIZE |
            ActivityInfo.CONFIG_SCREEN_LAYOUT |
            ActivityInfo.CONFIG_DENSITY;
        for (Class<? extends Activity> activityClass : java.util.Arrays.asList(OAuth2LoginActivity.class, TwitterLoginActivity.class)) {
            ActivityInfo info = RuntimeEnvironment.getApplication()
                .getPackageManager()
                .getActivityInfo(new ComponentName(RuntimeEnvironment.getApplication(), activityClass), 0);
            assertEquals(activityClass.getSimpleName() + " must handle fold/resize itself", required, info.configChanges & required);
            assertEquals(
                activityClass.getSimpleName() + " must still recreate on a light/dark switch",
                0,
                info.configChanges & ActivityInfo.CONFIG_UI_MODE
            );
        }
    }

    @Test
    public void oauth2WebViewSurvivesAFoldWithoutReloading() {
        assertSurvivesFold(OAuth2LoginActivity.class);
    }

    @Test
    public void twitterWebViewSurvivesAFoldWithoutReloading() {
        assertSurvivesFold(TwitterLoginActivity.class);
    }

    private static <T extends Activity> void assertSurvivesFold(Class<T> activityClass) {
        Intent intent = new Intent();
        intent.putExtra(OAuth2LoginActivity.EXTRA_AUTH_URL, "https://provider.example.com/authorize");
        intent.putExtra(OAuth2LoginActivity.EXTRA_REDIRECT_URL, "https://app.example.com/callback");
        ActivityController<T> controller = Robolectric.buildActivity(activityClass, intent).setup();
        Activity before = controller.get();
        WebView webViewBefore = find(contentContainer(before), WebView.class);

        // Unfolding a Pixel Fold: the cover screen (~411x914dp) becomes the inner screen (~841x701dp).
        Configuration unfolded = new Configuration(before.getResources().getConfiguration());
        unfolded.screenWidthDp = 841;
        unfolded.screenHeightDp = 701;
        unfolded.smallestScreenWidthDp = 701;
        unfolded.orientation = Configuration.ORIENTATION_LANDSCAPE;
        controller.configurationChange(unfolded);

        assertSame("activity must not be recreated", before, controller.get());
        assertSame("the provider page must not be reloaded", webViewBefore, find(contentContainer(controller.get()), WebView.class));
        assertFalse(controller.get().isFinishing());
    }

    private static void assertCancelledByUser(Activity activity, String userCancelledExtra) {
        ShadowActivity shadow = Shadows.shadowOf(activity);
        assertTrue(activity.isFinishing());
        assertEquals(Activity.RESULT_CANCELED, shadow.getResultCode());
        Intent result = shadow.getResultIntent();
        assertNotNull(result);
        assertTrue(result.getBooleanExtra(userCancelledExtra, false));
        assertEquals("User cancelled", result.getStringExtra("error"));
    }

    private static <T extends Activity> Activity start(Class<T> activityClass) {
        Intent intent = new Intent();
        intent.putExtra(OAuth2LoginActivity.EXTRA_AUTH_URL, "https://provider.example.com/authorize");
        intent.putExtra(OAuth2LoginActivity.EXTRA_REDIRECT_URL, "https://app.example.com/callback");
        ActivityController<T> controller = Robolectric.buildActivity(activityClass, intent);
        return controller.setup().get();
    }

    private static FrameLayout contentContainer(Activity activity) {
        ViewGroup content = activity.findViewById(android.R.id.content);
        return (FrameLayout) content.getChildAt(0);
    }

    private static <V extends View> V find(ViewGroup parent, Class<V> type) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            View child = parent.getChildAt(i);
            if (type.isInstance(child)) {
                return type.cast(child);
            }
        }
        throw new AssertionError("No " + type.getSimpleName() + " in " + parent);
    }
}
