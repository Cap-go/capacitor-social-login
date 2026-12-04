package ee.forgr.capacitor.social.login;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.app.Activity;
import android.content.Intent;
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
