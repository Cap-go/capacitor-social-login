package ee.forgr.capacitor.social.login;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/**
 * Shared native chrome for the in-app login WebViews ({@link OAuth2LoginActivity}, {@link TwitterLoginActivity}).
 *
 * <ul>
 *   <li>Shows a centered indeterminate progress indicator until the provider's page first draws, instead of a blank screen.</li>
 *   <li>Keeps the page clear of the status bar, navigation bar, display cutout and keyboard when Android enforces edge-to-edge
 *       (Android 15+ with targetSdk 35+).</li>
 *   <li>Uses a light or dark background that matches the system theme while the page loads.</li>
 *   <li>Routes the system back gesture to the cancel handler on Android 13+ (predictive back), where {@code onBackPressed()}
 *       is no longer called for apps that opt in to or target the new back behavior.</li>
 * </ul>
 */
final class LoginWebViewChrome {

    static final int LIGHT_BACKGROUND = Color.WHITE;
    static final int DARK_BACKGROUND = 0xFF121212;
    private static final long REVEAL_DURATION_MS = 150;

    private final View webView;
    private final ProgressBar progressBar;
    private boolean revealed;

    private LoginWebViewChrome(View webView, ProgressBar progressBar) {
        this.webView = webView;
        this.progressBar = progressBar;
    }

    /** Wraps the WebView in a themed container with a loading indicator and sets it as the activity content. */
    static LoginWebViewChrome install(Activity activity, View webView, Runnable onCancel) {
        boolean dark = isNightMode(activity);
        int background = dark ? DARK_BACKGROUND : LIGHT_BACKGROUND;
        Window window = activity.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(background));

        FrameLayout container = new FrameLayout(activity);
        container.setBackgroundColor(background);
        container.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        // Keep the WebView laid out (so the page loads at its real size) but hidden until it has content to show.
        webView.setVisibility(View.INVISIBLE);
        container.addView(
            webView,
            new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT)
        );

        ProgressBar progressBar = new ProgressBar(activity);
        progressBar.setIndeterminate(true);
        progressBar.setContentDescription(activity.getString(R.string.social_login_loading));
        container.addView(
            progressBar,
            new FrameLayout.LayoutParams(FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.CENTER)
        );

        // Set the content first: it creates the window decor, which Window.getInsetsController() dereferences on API 35+.
        activity.setContentView(container);
        if (isEdgeToEdgeEnforced(Build.VERSION.SDK_INT, activity.getApplicationInfo().targetSdkVersion)) {
            applyEdgeToEdge(window, container, dark);
        }
        registerBackCallback(activity, onCancel);
        return new LoginWebViewChrome(webView, progressBar);
    }

    /** Hides the loading indicator and fades the page in. Safe to call more than once. */
    void reveal() {
        if (revealed) {
            return;
        }
        revealed = true;
        progressBar.setVisibility(View.GONE);
        webView.setAlpha(0f);
        webView.setVisibility(View.VISIBLE);
        // ViewPropertyAnimator honors the system animator duration scale, so reduced/disabled animations shorten or skip this fade.
        webView.animate().alpha(1f).setDuration(REVEAL_DURATION_MS).setInterpolator(new DecelerateInterpolator()).start();
    }

    boolean isRevealed() {
        return revealed;
    }

    static boolean isEdgeToEdgeEnforced(int sdkInt, int targetSdkVersion) {
        return sdkInt >= 35 && targetSdkVersion >= 35;
    }

    static boolean isNightMode(Activity activity) {
        int nightMode = activity.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        return nightMode == Configuration.UI_MODE_NIGHT_YES;
    }

    private static void applyEdgeToEdge(Window window, View container, boolean dark) {
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        container.setOnApplyWindowInsetsListener((view, insets) -> {
            Insets bars = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return WindowInsets.CONSUMED;
        });
        container.requestApplyInsets();
        WindowInsetsController controller = window.getInsetsController();
        if (controller != null) {
            int lightBars = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
            controller.setSystemBarsAppearance(dark ? 0 : lightBars, lightBars);
        }
    }

    private static void registerBackCallback(Activity activity, Runnable onCancel) {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        OnBackInvokedCallback callback = onCancel::run;
        activity.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(OnBackInvokedDispatcher.PRIORITY_DEFAULT, callback);
    }
}
