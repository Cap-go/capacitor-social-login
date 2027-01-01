# @capgo/capacitor-social-login

Add Google, Apple, Facebook and other social sign-ins to your Capacitor app with one plugin and one API across iOS, Android and the web.

<a href="https://capgo.app/?ref=plugin_social_login"><img src="https://capgo.app/readme-banner.svg?repo=Cap-go/capacitor-social-login" alt="Capgo - Build Capacitor apps with AI, ship updates instantly" /></a>

<div align="center">
  <p><b>Capgo</b>: push fixes to your Capacitor users in minutes, build signed iOS and Android apps without a Mac, and roll back in one click.</p>
  <h2><a href="https://capgo.app/register/?ref=plugin_social_login">➡️ Get started for free</a></h2>
  <p>14-day unlimited free trial. No credit card required</p>
</div>

> 🤖 **Building with an AI coding agent?** Install [Capgo skills](https://capgo.app/skills/?ref=plugin_social_login) so Claude Code, Codex, Cursor, Copilot, or Gemini CLI know how to install and use `@capgo/capacitor-social-login` in your Capacitor app: `npx skills add Cap-go/capgo-skills`. Then ask your agent: *"Add @capgo/capacitor-social-login to my Capacitor app and wire it up."* [Agent setup guides](https://capgo.app/agents/?ref=plugin_social_login) · [Hosted MCP](https://capgo.app/docs/ai/mcp/?ref=plugin_social_login)

<p align="center">
  <img src="https://raw.githubusercontent.com/Cap-go/capacitor-social-login/main/assets/github-social-preview.png" alt="@capgo/capacitor-social-login for Capacitor apps" width="300" />
</p>

## Built and maintained with AI

We build, improve and fix our plugins with heavy use of AI, so issues usually get fixed in under a day and pull requests get feedback the same day. A human still reviews, tests and merges 50+ pull requests daily.

- Most plugin issues get a fix pull request the same day, often within a couple of hours, and are usually resolved in one to two days.
- Every pull request goes through our AI review system, usually within minutes.
- Our AI pre-checks tests, code review, conventions and security, then a human reviews, tests and merges.
- A human, Martin, reviews, tests and merges 50+ pull requests every day.
- In the last 90 days, 95% of plugin issues were resolved.

[Learn more about how we build with AI](https://capgo.app/docs/plugins/ai-engineering/)

## Key features

- **Foldable ready**: tested on iPhone Duo. See [Foldables, tablets and split screen](#foldables-tablets-and-split-screen).
- **Many providers**: Google, Apple, Facebook, Twitter (X), LinkedIn, TikTok, Telegram and generic OAuth2.
- **One API**: `initialize()`, `login()`, `logout()`, `isLoggedIn()` and `getAuthorizationCode()`.
- **Tokens**: `refresh()`, `refreshToken()`, `decodeIdToken()` and expiry helpers.
- **Native sign-in**: Sign in with Apple, Google Sign-In and the Facebook SDK on iOS, Credential Manager on Android.
- **Web OAuth**: `handleRedirectCallback()` and `openSecureWindow()` for redirect and popup flows.
- **Platforms**: iOS, Android and Web. Check the docs for each provider's setup on each platform.

## Fork Information
This plugin is a fork of [@codetrix-studio/capacitor-google-auth](https://github.com/CodetrixStudio/CapacitorGoogleAuth). We created this fork because the original plugin is "virtually" archived with no way to reach the maintainer in any medium, and only one person (@reslear) has write rights but doesn't handle native code.

If you're currently using `@codetrix-studio/capacitor-google-auth`, we recommend migrating to this plugin. You can follow our [migration guide here](https://github.com/Cap-go/capacitor-social-login/blob/main/MIGRATION_CODETRIX.md).

## About
All social logins in one plugin

This plugin implements social auth for:
- Google (with credential manager)
- Apple (with OAuth on android)
- Facebook (with latest SDK)
- Twitter/X (OAuth 2.0)
- Telegram (Login Widget)
- LinkedIn (OAuth 2.0 / OpenID Connect)
- TikTok (Login Kit / OAuth2)
- AnyOAuth (Google, GitHub and passwordless email through one OAuth 2.0 broker)
- Generic OAuth2 (supports multiple providers: GitHub, Azure AD, Auth0, Okta, and any OAuth2-compliant server)

This plugin is the all-in-one solution for social authentication on Web, iOS, and Android.
It is our official alternative to the Appflow Social Login plugin.

## Ionic Auth Connect compatibility

This plugin is designed to be compatible with Ionic Auth Connect provider names using the built-in OAuth2 engine.
Use the Auth Connect preset wrapper (`SocialLoginAuthConnect`) to log in with `auth0`, `azure`, `cognito`, `okta`, and `onelogin`.

- Compatibility guide: https://github.com/Cap-go/capacitor-social-login/blob/main/docs/auth_connect_compatibility.md
- Migration guide: https://github.com/Cap-go/capacitor-social-login/blob/main/MIGRATION_AUTH_CONNECT.md
- Keycloak setup: https://github.com/Cap-go/capacitor-social-login/blob/main/docs/setup_keycloak.md

## Migrating from v8 to v9

v9 of `@capgo/capacitor-social-login` targets Capacitor 9. Update Capacitor and this plugin together, then sync the native projects:

```bash
npm install @capacitor/core@^9.0.0 @capacitor/cli@^9.0.0 @capacitor/ios@^9.0.0 @capacitor/android@^9.0.0 @capgo/capacitor-social-login@^9.0.0
npx cap sync
```

Capacitor 9 needs Node.js 24+, iOS 16+ (Xcode 27) and Android minSdk 26 / compileSdk 37. Follow the official [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) for the app side changes.

No plugin API was removed: the JavaScript API of v9 is the same as v8.

## Documentation

Best experience to read the doc here:

https://capgo.app/docs/plugins/social-login/getting-started/

## Compatibility

| Plugin version | Capacitor compatibility | Maintained |
| -------------- | ----------------------- | ---------- |
| v9.\*.\* | v9.\*.\* | ✅ |
| v8.\*.\* | v8.\*.\* | On demand |
| v7.\*.\*       | v7.\*.\*                | On demand   |
| v6.\*.\*       | v6.\*.\*                | ❌          |
| v5.\*.\*       | v5.\*.\*                | ❌          |

> **Note:** The major version of this plugin follows the major version of Capacitor. Use the version that matches your Capacitor installation (e.g., plugin v9 for Capacitor 9). Only the latest major version is actively maintained.

## Foldables, tablets and split screen

Sign-in sheets re-lay out when the device folds or unfolds, so users don't lose a login half way through.

- **iPhone Duo**: tested on the iPhone Duo simulator (iOS 27.2) on the folded cover screen, the unfolded inner screen, and through a live fold and unfold.
- **Android foldables (Galaxy Z Fold, Pixel Fold), tablets and multi-window**: the login WebView screens are kept across a fold instead of being restarted. Apple login with `useBroadcastChannel: true` uses a dialog owned by your activity, so declare `orientation|keyboardHidden|keyboard|screenSize|smallestScreenSize|screenLayout|navigation|density` in `android:configChanges` (the fold-related entries of the current Capacitor app template, which also lists `locale|uiMode`; only add `uiMode` if your app handles theme changes itself, and check projects created from older templates for missing entries) to keep it through a fold.

## Install

You can use our AI-Assisted Setup to install the plugin. Add the Capgo skills to your AI tool using the following command:

```bash
npx skills add https://github.com/cap-go/capacitor-skills --skill capacitor-plugins
```

Then use the following prompt:

```text
Use the `capacitor-plugins` skill from `cap-go/capacitor-skills` to install the `@capgo/capacitor-social-login` plugin in my project.
```

If you prefer Manual Setup, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capgo/capacitor-social-login
npx cap sync
```

## Dynamic Provider Dependencies

You can configure which providers to include to reduce app size. This is especially useful if you only need specific providers.

### Configuration

Add provider configuration to your `capacitor.config.ts`:

```typescript
import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'com.example.app',
  appName: 'MyApp',
  webDir: 'dist',
  plugins: {
    SocialLogin: {
      providers: {
        google: true,      // true = enabled (bundled), false = disabled (not bundled)
        facebook: true,   // Use false to reduce app size
        apple: true,      // Apple uses system APIs only (no third-party networking dependency)
        twitter: false   // false = disabled (not bundled)
      },
      logLevel: 1 // Warnings and errors only
    }
  }
};

export default config;
```

### Provider Configuration

- **`true`** (default): Provider is enabled - dependencies are bundled in final APK/IPA
- **`false`**: Provider is disabled - dependencies are not bundled in final APK/IPA

### Notes

- Changes require running `npx cap sync` to take effect
- If configuration is not provided, all providers default to `true` (enabled, backward compatible)
- **Important**: Disabling a provider (`false`) will make it unavailable at runtime, regardless of whether it actually adds any dependencies. The provider will be disabled even if it uses only system APIs.
- This configuration only affects iOS and Android platforms; it does not affect the web platform.
- **Important**: Using `false` means the dependency won't be bundled, but the plugin code still compiles against it. Ensure the consuming app includes the dependency if needed.
- **Facebook**: When `facebook: false`, the Facebook SDK is omitted and the plugin compiles a provider stub in its own package, no `com.facebook.*` classes are shipped (avoids privacy-scanner false positives).
- **Apple (iOS)**: `apple: true` enables Sign in with Apple (AuthenticationServices). Redirect URL and backend token exchange use Foundation URLSession, so no third-party networking library is required. `apple: false` disables Apple authentication at runtime, including basic Sign in with Apple, consistent with the rule above that `false` providers are unavailable at runtime.
- Apple Sign-In on Android uses OAuth flow without external SDK dependencies
- Twitter uses standard OAuth 2.0 flow without external SDK dependencies

### Example: Reduce App Size

To only include Google Sign-In and disable others:

```typescript
plugins: {
  SocialLogin: {
    providers: {
      google: true,      // Enabled
      facebook: false,   // Disabled (not bundled)
      apple: true,       // Enabled
      twitter: false     // Disabled (not bundled)
    }
  }
}
```

## Apple

[How to get the credentials](https://github.com/Cap-go/capacitor-social-login/blob/main/docs/setup_apple.md)
[How to setup redirect url](https://github.com/Cap-go/capacitor-social-login/blob/main/docs/apple_redirect_url.png)

### Android configuration

For android you need a server to get the callback from the apple login. As we use the web SDK .

Call the `initialize` method with the `apple` provider

```typescript
await SocialLogin.initialize({
  apple: {
    clientId: 'your-client-id',
    redirectUrl: 'your-redirect-url',
  },
});
const res = await SocialLogin.login({
  provider: 'apple',
  options: {
    scopes: ['email', 'name'],
  },
});
```

### iOS configuration

call the `initialize` method with the `apple` provider

```typescript
await SocialLogin.initialize({
  apple: {
    clientId: 'your-client-id', // it not used at os level only in plugin to know which provider initialize
  },
});
const res = await SocialLogin.login({
  provider: 'apple',
  options: {
    scopes: ['email', 'name'],
  },
});
```

## Facebook

Docs: [How to setup facebook login](https://capgo.app/docs/plugins/social-login/facebook/)

📘 **[Complete Facebook Business Login Guide](./docs/facebook_business_login.md)** - Learn how to access Instagram, Pages, and business features

### Facebook Business Login

This plugin fully supports Facebook Business Login for accessing business-related features and permissions. Business accounts can request additional permissions beyond standard consumer login, including Instagram and Pages management.

Works on **iOS**, **Android**, and **Web**. After login, use `providerSpecificCall` to fetch business fields (e.g., `instagram_business_account`, Pages) on every platform.

**Supported Business Permissions:**
- `instagram_basic` - Access to Instagram Basic Display API
- `instagram_manage_insights` - Access to Instagram Insights
- `pages_show_list` - List of Pages the person manages
- `pages_read_engagement` - Read engagement data from Pages
- `pages_manage_posts` - Manage posts on Pages
- `business_management` - Manage business assets
- And many more - see [Facebook Permissions Reference](https://developers.facebook.com/docs/permissions/reference)

**Configuration Requirements:**
1. Your Facebook app must be configured as a Business app in the Facebook Developer Console
2. Business permissions may require Facebook's App Review before production use
3. Your app must comply with Facebook's Business Use Case policies

**Example - Instagram Basic Access:**
```typescript
await SocialLogin.initialize({
  facebook: {
    appId: 'your-business-app-id',
    clientToken: 'your-client-token',
  },
});

const res = await SocialLogin.login({
  provider: 'facebook',
  options: {
    permissions: [
      'email', 
      'public_profile',
      'instagram_basic',           // Instagram account info
      'pages_show_list',           // List of managed Pages
      'pages_read_engagement'      // Page engagement data
    ],
  },
});

// Access Instagram data through Facebook Graph API
const profile = await SocialLogin.providerSpecificCall({
  call: 'facebook#getProfile',
  options: {
    fields: ['id', 'name', 'email', 'instagram_business_account'],
  },
});
```

**Example - Pages Management:**
```typescript
const res = await SocialLogin.login({
  provider: 'facebook',
  options: {
    permissions: [
      'email',
      'pages_show_list',
      'pages_manage_posts',
      'pages_read_engagement',
    ],
  },
});

// Fetch user's managed pages with Instagram accounts
const profile = await SocialLogin.providerSpecificCall({
  call: 'facebook#getProfile',
  options: {
    fields: ['id', 'name', 'accounts{id,name,instagram_business_account}'],
  },
});
```

**Important Notes:**
- Testing: You can test business permissions with test users and development apps without App Review
- Production: Most business permissions require Facebook App Review before going live
- Rate Limits: Business APIs have different rate limits - review Facebook's documentation
- Setup: Follow [Facebook Business Integration Guide](https://developers.facebook.com/docs/development/create-an-app/app-dashboard/business-integrations)

### Android configuration

More information can be found here: https://developers.facebook.com/docs/android/getting-started

Then call the `initialize` method with the `facebook` provider

```typescript
await SocialLogin.initialize({
  facebook: {
    appId: 'your-app-id',
    clientToken: 'your-client-token',
  },
});
const res = await SocialLogin.login({
  provider: 'facebook',
  options: {
    permissions: ['email', 'public_profile'],
  },
});
```

### iOS configuration

#### Info.plist (all Capacitor versions)

Every app, with or without UIScene, needs these settings. Add the following in the `ios/App/App/Info.plist` file inside the outermost `<dict>`.

If `Info.plist` already has a `CFBundleURLTypes` key (for example from the Google setup), do not add a second one. Append only the Facebook `<dict>` (the one with `fb[APP_ID]`) to the existing `CFBundleURLTypes` array and keep every existing URL type, otherwise another provider's callback scheme can stop working.

The same applies to `LSApplicationQueriesSchemes`: if it already exists, do not add a second key. Append the Facebook `<string>` entries to the existing array and keep every existing scheme, otherwise `canOpenURL` checks for other integrations can stop working.

```xml

<key>CFBundleURLTypes</key>
<array>
    <dict>
        <key>CFBundleURLSchemes</key>
        <array>
            <string>fb[APP_ID]</string>
        </array>
    </dict>
</array>
<key>FacebookAppID</key>
<string>[APP_ID]</string>
<key>FacebookClientToken</key>
<string>[CLIENT_TOKEN]</string>
<key>FacebookDisplayName</key>
<string>[APP_NAME]</string>
<key>LSApplicationQueriesSchemes</key>
<array>
    <string>fbapi</string>
    <string>fbauth</string>
    <string>fb-messenger-share-api</string>
    <string>fbauth2</string>
    <string>fbshareextension</string>
</array>
```

More information can be found here: https://developers.facebook.com/docs/facebook-login/ios

#### Capacitor 8.5+ (UIScene)

If your app uses `UIApplicationSceneManifest` (Capacitor 8.5+ / `npx cap migrate`), URL opens go to `SceneDelegate.swift`. Keep Facebook SDK startup in `AppDelegate.application(_:didFinishLaunchingWithOptions:)`, and forward all URL contexts to `SceneDelegateProxy` in `scene(_:openURLContexts:)`. Do not also call the Facebook SDK URL handler in SceneDelegate, or the URL reaches the SDK twice.

`AppDelegate.swift` (required for UIScene apps too; Facebook SDK still initializes at launch):

```swift
import UIKit
import Capacitor
import FBSDKCoreKit

func application(_ application: UIApplication, didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey: Any]?) -> Bool {
    FBSDKCoreKit.ApplicationDelegate.shared.application(
        application,
        didFinishLaunchingWithOptions: launchOptions
    )
    return true
}
```

`SceneDelegate.swift` (URL opens only; no direct Facebook SDK calls):

```swift
import UIKit
import Capacitor

func scene(_ scene: UIScene, openURLContexts URLContexts: Set<UIOpenURLContext>) {
    // Forward every context. SceneDelegateProxy posts capacitorOpenURL, and this
    // plugin's observer passes the URL to the Facebook SDK exactly once.
    SceneDelegateProxy.shared.scene(scene, openURLContexts: URLContexts)
}
```

This plugin calls the Facebook SDK URL handler when it receives Capacitor's `capacitorOpenURL` notification (custom schemes) and `capacitorOpenUniversalLink` (HTTPS App Links from `scene(_:continue:)`), so direct Facebook SDK calls in SceneDelegate are not needed. Forwarding every URL context to `SceneDelegateProxy` is still required: without it, `capacitorOpenURL` is never posted and the plugin never sees the callback.

#### Before Capacitor 8.5 (AppDelegate URL handler)

In file `ios/App/App/AppDelegate.swift` add or replace the following:

```swift
import UIKit
import Capacitor
import FBSDKCoreKit

@UIApplicationMain
class AppDelegate: UIResponder, UIApplicationDelegate {

    var window: UIWindow?

    func application(_ application: UIApplication, didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey: Any]?) -> Bool {
        // Override point for customization after application launch.
        FBSDKCoreKit.ApplicationDelegate.shared.application(
            application,
            didFinishLaunchingWithOptions: launchOptions
        )

        return true
    }

    ...

    func application(_ app: UIApplication, open url: URL, options: [UIApplication.OpenURLOptionsKey: Any] = [:]) -> Bool {
        // Forward every URL so Capacitor posts capacitorOpenURL. This plugin's observer calls the Facebook SDK handler.
        return ApplicationDelegateProxy.shared.application(app, open: url, options: options)
    }
}

```



#### Initialize the Facebook provider

Then call the `initialize` method with the `facebook` provider

```typescript
await SocialLogin.initialize({
  facebook: {
    appId: 'your-app-id',
  },
});
const res = await SocialLogin.login({
  provider: 'facebook',
  options: {
    permissions: ['email', 'public_profile'],
  },
});
```

## Google

[How to get the credentials](https://github.com/Cap-go/capacitor-social-login/blob/main/docs/setup_google.md)

### Complete Configuration Example

For Google login to work properly across all platforms, you need different client IDs and must understand the requirements for each mode:

```typescript
await SocialLogin.initialize({
  google: {
    webClientId: 'YOUR_WEB_CLIENT_ID',        // Required for Android and Web
    iOSClientId: 'YOUR_IOS_CLIENT_ID',        // Required for iOS  
    iOSServerClientId: 'YOUR_WEB_CLIENT_ID',  // Required for iOS offline mode and server authorization (same as webClientId)
    mode: 'online',  // 'online' or 'offline'
  }
});
```

**Important Notes:**
- `webClientId`: Required for Android and Web platforms
- `iOSClientId`: Required for iOS platform  
- `iOSServerClientId`: Required when using `mode: 'offline'` on iOS or when you need to verify the token on the server (should be the same value as `webClientId`)
- `mode: 'offline'`: Returns only `serverAuthCode` for backend authentication, no user profile data, and `refresh()` is not available in-app. Exchange `serverAuthCode` on your backend and refresh there.
- `mode: 'online'`: Returns user profile data and access tokens (default). On Android, default online login still runs `AuthorizationClient` and returns an `accessToken` when Google provides one. Set `skipAuthOnlyAuthorizationAfterSignIn: true` in `initialize()` if authorize hangs on stock `BridgeActivity`, or if login rejects because authorization needs user interaction that stock `BridgeActivity` cannot route (then `accessToken` may be `null`; use `idToken` for auth).

### Android configuration

The implementation use the new library of Google who use Google account at Os level, make sure your device does have at least one google account connected

Call the `initialize` method with the `google` provider:

```typescript
await SocialLogin.initialize({
  google: {
    webClientId: 'your-web-client-id', // Required: the web client id for Android and Web
  },
});
const res = await SocialLogin.login({
  provider: 'google',
  options: {},
});
```

Optional hang workaround on stock `BridgeActivity` (skips authorize; `accessToken` may be `null`):

```typescript
await SocialLogin.initialize({
  google: {
    webClientId: 'your-web-client-id',
    skipAuthOnlyAuthorizationAfterSignIn: true,
  },
});
```

**Custom Google API scopes on Android** require a modified `MainActivity` that implements `ModifiedMainActivityForSocialLoginPlugin` and forwards `onActivityResult` to the plugin (see [example-app/android/.../MainActivity.java](example-app/android/app/src/main/java/app/capgo/plugin/SocialLogin/MainActivity.java)). On a stock `BridgeActivity`, do not pass a `scopes` array to `login()`; even `['email', 'profile']` is rejected because those scopes are already included by default.

```typescript
// Only after MainActivity implements ModifiedMainActivityForSocialLoginPlugin:
const resWithScopes = await SocialLogin.login({
  provider: 'google',
  options: {
    scopes: ['https://www.googleapis.com/auth/drive.readonly'],
  },
});
```

```typescript
// Misleading on stock BridgeActivity (will reject at runtime):
// await SocialLogin.login({ provider: 'google', options: { scopes: ['email', 'profile'] } });
```

#### Android troubleshooting (Credential Manager, SHA-1, and Firebase)

On Android this plugin uses **Google Credential Manager** (`androidx.credentials` + Sign in with Google), not the legacy `GoogleSignInClient` API. Logcat errors such as `GetCredentialCustomException: [28444] Developer console is not set up correctly` come from that stack.

Filter Logcat with `GoogleProvider` or `CapgoSocialLogin` after a failed login. The plugin logs your **package name**, **signing SHA-1**, and a masked **webClientId** to help compare against Google Cloud Console.

##### Required Google Cloud setup (all in the same project)

You need **two kinds** of OAuth 2.0 client IDs:

| Client type | Used for | Where it goes |
|-------------|----------|---------------|
| **Web application** | Server / ID token audience | `webClientId` in `SocialLogin.initialize()` |
| **Android** (one per signing key) | Proves your APK is allowed to call Google | Google Cloud Console only, **do not** pass this ID to `webClientId` |

Common mistake: using the **Android** client ID as `webClientId`. Credential Manager requires the **Web** client ID there. The Android client only needs the correct **package name + SHA-1** registered in the console.

Create one Android OAuth client for **each** certificate that signs builds you test:

- **Debug**, from `./gradlew signingReport` (debug variant)
- **Release**, from the APK/AAB you actually install (see below)
- **Play App Signing**, from Play Console → **App integrity** → **App signing key certificate** (required for Play Store builds even if your upload key SHA-1 is already registered)

The `applicationId` in `android/app/build.gradle` must match the Android OAuth client package name exactly (including any `.debug` suffix if you use one).

If the OAuth consent screen is in **Testing** mode, add every Google account you test with under **Audience → Test users**. Publishing the app to Production is **not** required for `email` / `profile` scopes. **Digital Asset Links** (`assetlinks.json`) are **not** required for Sign in with Google via Credential Manager.

Google Cloud changes can take **up to a few hours** to propagate; a device restart alone may not be enough.

##### Error `[28444] Developer console is not set up correctly`

This almost always means Google rejected the combination of **installed APK signing certificate**, **package name**, and **webClientId`. Work through this checklist:

1. Confirm `webClientId` is the **Web application** client ID (ends with `.apps.googleusercontent.com`).
2. Run the app, reproduce the failure, and read Logcat (`GoogleProvider`) for `signingSha1=` and `package=`.
3. In [Google Cloud Console → Credentials](https://console.cloud.google.com/apis/credentials), open your **Android** OAuth client and verify that **exact** package name and SHA-1 are listed.
4. If testing a **release** build, register the SHA-1 from that build, not only the debug keystore.
5. If the app is distributed via **Play Store**, also register the **Play App Signing** SHA-1.
6. Ensure Web and Android clients live in the **same** Google Cloud project.
7. If consent screen is in Testing, confirm the Google account is a **test user**.
8. Wait and retry after console changes.

`USER_CANCELLED` after picking an account on a misconfigured debug build can still be a SHA-1 / client-ID mismatch, fix the console setup above first.

##### Error `[16] Account reauth failed`

This error comes from Google Credential Manager when re-authenticating a cached Google account fails. It often affects **only some users** on the same build while others sign in normally.

**Automatic recovery:** On the first `[16]` failure, the plugin clears Credential Manager credential-selection state and retries once with the standard sign-in UI (`filterByAuthorizedAccounts: false`). No app code change is required for this retry.

If the retry still fails for specific users, check:

1. **OAuth consent screen**, must be **External** (Internal / Workspace-only blocks consumer `@gmail.com` accounts).
2. **Testing mode**, every failing Google account must be listed under **Audience → Test users**.
3. **Sign in with Google setting**, the user may have disabled your app under Google Account → **Sign in with Google**.
4. **Family Link / supervised accounts**, ensure `filterByAuthorizedAccounts` is not explicitly set to `true` (the default is `false`; see [Family Link section](#google-sign-in-with-family-link-supervised-accounts) below).
5. **Play App Signing SHA-1**, still required for Play Store builds even when most users succeed (some device/account paths are stricter).
6. **Explicit override**, if your app sets `filterByAuthorizedAccounts: true`, set it back to `false` for affected users; the default already skips authorized-account filtering.

After a failure, filter Logcat for `GoogleProvider`, the plugin logs `package`, `signingSha1`, and `webClientId`.

##### Extract SHA-1 from the build you install

Debug / local builds:

```bash
cd android && ./gradlew signingReport
```

Signed release APK:

```bash
keytool -printcert -jarfile android/app/release/app-release.apk
```

Then add that SHA-1 to an Android OAuth client (package name + SHA-1) in Google Cloud Console, reinstall the **same** signed APK, and test again:

```bash
adb install android/app/release/app-release.apk
```

##### Reading the login result (Firebase and backends)

Tokens are nested under `result`:

```ts
const login = await SocialLogin.login({ provider: 'google' });
const idToken = login.result?.idToken; // not login.idToken
```

For Firebase Auth, create credentials with that `idToken` and use the **Web** Client ID as `webClientId` in `initialize`.

### iOS configuration

Call the `initialize` method with the `google` provider:

```typescript
await SocialLogin.initialize({
  google: {
    iOSClientId: 'your-ios-client-id',           // Required: the iOS client id
    iOSServerClientId: 'your-web-client-id',     // Required for offline mode: same as webClientId
    mode: 'online',  // 'online' for user data, 'offline' for server auth code only
  },
});
const res = await SocialLogin.login({
  provider: 'google',
  options: {
    scopes: ['email', 'profile'],
  },
});
```

#### iOS OAuth redirect URLs (Google Sign-In)

Google Sign-In completes through a custom URL scheme callback. On **Capacitor 8.5+** with the [UIScene lifecycle](https://capacitorjs.com/docs/updating/8-5), that callback is delivered to `SceneDelegate.scene(_:openURLContexts:)`, not `AppDelegate.application(_:open:options:)`. See [docs/setup_google.md](https://github.com/Cap-go/capacitor-social-login/blob/main/docs/setup_google.md#url-opens-with-capacitor-85-uiscene) for the `SceneDelegate.swift` snippet.

**Automatic handling:** This plugin listens for Capacitor's `capacitorOpenURL` notification (posted from both AppDelegate and SceneDelegate paths) and calls `GIDSignIn.sharedInstance.handle(url)` when the Google Sign-In SDK is linked. Direct `GIDSignIn.sharedInstance.handle(url)` calls in `SceneDelegate` or `AppDelegate` are not needed once `SocialLogin.initialize()` runs. Forwarding URL opens to `SceneDelegateProxy` (UIScene) or `ApplicationDelegateProxy` (AppDelegate) is still required, since that is what posts `capacitorOpenURL`.

**Offline Mode Behavior:**
When using `mode: 'offline'`, the login response will only contain:
```typescript
{
  provider: 'google',
  result: {
    serverAuthCode: 'auth_code_for_backend',
    responseType: 'offline'
  }
  // Note: No user profile data is returned in offline mode
}
```

`serverAuthCode` is for your backend. In offline mode you should exchange it on your server for access and refresh tokens, then refresh those tokens on the server side. Calling `SocialLogin.refresh({ provider: 'google' ... })` is not supported in offline mode.

### Web

Initialize method to create a script tag with Google lib. We cannot know when it's ready so be sure to do it early in web otherwise it will fail.

On Web, Google `refresh()` is not implemented, even when using `mode: 'online'`. Call `SocialLogin.login({ provider: 'google', ... })` again to obtain a fresh token.

## Telegram

Telegram uses the [Login Widget](https://core.telegram.org/widgets/login) (`oauth.telegram.org`), not standard OAuth2. Create a bot with [@BotFather](https://t.me/BotFather), set the domain for the widget, and pass the **bot id** (not the bot token):

```typescript
await SocialLogin.initialize({
  telegram: {
    botId: '123456789',
    redirectUrl: 'https://your-app.example/auth/telegram', // or myapp://telegram-auth on native
    // Required on native when redirectUrl is a custom scheme
    origin: 'https://your-app.example',
    requestAccess: 'write',
  },
});

const res = await SocialLogin.login({
  provider: 'telegram',
  options: {},
});

// Verify `res.result.hash` on your backend with the bot token.
// Reject stale or future `res.result.authDate` values before creating a session.
// Never ship the bot token in the app.
console.log(res.result.profile.id, res.result.hash);
```

## LinkedIn

LinkedIn is a convenience wrapper around the generic OAuth2 engine (OpenID Connect `userinfo`).

Register a web app in the [LinkedIn Developer Portal](https://www.linkedin.com/developers/apps) with the **Sign In with LinkedIn using OpenID Connect** product, then:

```typescript
await SocialLogin.initialize({
  linkedin: {
    clientId: 'your-linkedin-client-id',
    redirectUrl: 'https://your-app.example/auth/linkedin',
    // Optional: only if your LinkedIn app is a confidential client
    // clientSecret: 'your-linkedin-client-secret',
  },
});

const res = await SocialLogin.login({
  provider: 'linkedin',
  options: {
    // defaults to 'openid profile email'
  },
});

console.log(res.result.accessToken?.token);
console.log(res.result.resourceData); // LinkedIn userinfo payload
```

You can still configure LinkedIn yourself via `oauth2.linkedin` if you need custom endpoints.

## TikTok

TikTok Login Kit is a convenience wrapper around the generic OAuth2 engine. The plugin sends `client_key` (not `client_id`) and uses TikTok's v2 authorize/token endpoints. Login exchanges the authorization code in the plugin and does not return that code for backend exchange.

Create a TikTok developer app, enable Login Kit, and register your redirect URL, then:

```typescript
await SocialLogin.initialize({
  tiktok: {
    clientKey: 'your-tiktok-client-key',
    redirectUrl: 'https://your-app.example/auth/tiktok',
    // Optional confidential-client secret; prefer PKCE for public apps
    // clientSecret: 'your-tiktok-client-secret',
  },
});

const res = await SocialLogin.login({
  provider: 'tiktok',
  options: {
    // defaults to 'user.info.basic'
  },
});

console.log(res.result.accessToken?.token);
```

You can still configure TikTok yourself via `oauth2` plus `clientIdParamName: 'client_key'`.

## AnyOAuth

AnyOAuth is a convenience wrapper around the generic OAuth2 engine for [AnyOAuth](https://anyoauth.com/integrations/), an OAuth 2.0 broker for Google, GitHub and passwordless email. It uses PKCE S256 and scope `profile`.

Create an app in your AnyOAuth project and register your redirect URL, then:

```typescript
await SocialLogin.initialize({
  anyoauth: {
    clientId: 'your-anyoauth-client-id',
    redirectUrl: 'https://your-app.example/auth/anyoauth',
    // Optional: google (default), github or email
    // provider: 'google',
    // Optional confidential-client secret; public PKCE clients can omit it
    // clientSecret: 'your-anyoauth-client-secret',
  },
});

const res = await SocialLogin.login({
  provider: 'anyoauth',
  options: {},
});

console.log(res.result.accessToken?.token);
console.log(res.result.resourceData); // { subject, name, username, email, emailVerified, avatarUrl, ... }
```

The wrapper uses these endpoints:

- authorize: `https://api.anyoauth.com/authorize`
- token: `https://api.anyoauth.com/v1/token`
- profile: `https://api.anyoauth.com/v1/profile`

You can still configure AnyOAuth yourself via `oauth2` plus `additionalParameters: { provider: 'google' | 'github' | 'email' }` if you need custom endpoints.

## OAuth2 (Generic)

The plugin supports generic OAuth2 authentication, allowing you to integrate with any OAuth2-compliant provider (GitHub, Azure AD, Auth0, Okta, Keycloak, custom servers, etc.). You can configure multiple OAuth2 providers simultaneously.

For Keycloak, use the generic OAuth2 provider with your realm issuer URL. See the [Keycloak setup guide](./docs/setup_keycloak.md).

### Multi-Provider Configuration

```typescript
await SocialLogin.initialize({
  oauth2: {
    // GitHub OAuth2
    github: {
      appId: 'your-github-client-id',
      authorizationBaseUrl: 'https://github.com/login/oauth/authorize',
      accessTokenEndpoint: 'https://github.com/login/oauth/access_token',
      redirectUrl: 'myapp://oauth/github',
      scope: 'read:user user:email',
      pkceEnabled: true,
    },
    // Azure AD OAuth2
    azure: {
      appId: 'your-azure-client-id',
      authorizationBaseUrl: 'https://login.microsoftonline.com/common/oauth2/v2.0/authorize',
      accessTokenEndpoint: 'https://login.microsoftonline.com/common/oauth2/v2.0/token',
      redirectUrl: 'myapp://oauth/azure',
      scope: 'openid profile email',
      pkceEnabled: true,
      resourceUrl: 'https://graph.microsoft.com/v1.0/me',
    },
    // Auth0 OAuth2
    auth0: {
      appId: 'your-auth0-client-id',
      authorizationBaseUrl: 'https://your-tenant.auth0.com/authorize',
      accessTokenEndpoint: 'https://your-tenant.auth0.com/oauth/token',
      redirectUrl: 'myapp://oauth/auth0',
      scope: 'openid profile email offline_access',
      pkceEnabled: true,
      additionalParameters: {
        audience: 'https://your-api.example.com',
      },
    },
  },
});
```

## Auth Connect Presets (Auth0, Azure AD, Cognito, Okta, OneLogin)

If you want the same provider names as Ionic Auth Connect, use the preset wrapper. It maps those providers to the existing OAuth2 engine.

```typescript
import { SocialLoginAuthConnect } from '@capgo/capacitor-social-login';

await SocialLoginAuthConnect.initialize({
  authConnect: {
    auth0: {
      domain: 'https://your-tenant.auth0.com',
      clientId: 'your-auth0-client-id',
      redirectUrl: 'myapp://oauth/auth0',
      audience: 'https://your-api.example.com',
    },
    azure: {
      tenantId: 'common',
      clientId: 'your-azure-client-id',
      redirectUrl: 'myapp://oauth/azure',
    },
    okta: {
      issuer: 'https://dev-12345.okta.com/oauth2/default',
      clientId: 'your-okta-client-id',
      redirectUrl: 'myapp://oauth/okta',
    },
  },
});

const auth0Result = await SocialLoginAuthConnect.login({
  provider: 'auth0',
});
```

Notes:
- Presets can be overridden: any `oauth2` entry with the same provider key (for example, `oauth2: { auth0: ... }`) overrides the preset for that provider.
- If your provider uses non-standard endpoints, override `authorizationBaseUrl`, `accessTokenEndpoint`, `resourceUrl`, or `logoutUrl` in the preset.

### Login with a Specific Provider

```typescript
// Login with GitHub
const githubResult = await SocialLogin.login({
  provider: 'oauth2',
  options: {
    providerId: 'github',  // Required: must match key from initialize()
  },
});

// Login with Azure AD
const azureResult = await SocialLogin.login({
  provider: 'oauth2',
  options: {
    providerId: 'azure',
    scope: 'openid profile email',  // Optional: override default scopes
  },
});

console.log('Access Token:', azureResult.result.accessToken?.token);
console.log('ID Token:', azureResult.result.idToken);
console.log('User Data:', azureResult.result.resourceData);
```

### Check Login Status

```typescript
const status = await SocialLogin.isLoggedIn({
  provider: 'oauth2',
  providerId: 'github',  // Required for OAuth2
});
console.log('Is logged in:', status.isLoggedIn);
```

### Logout

```typescript
await SocialLogin.logout({
  provider: 'oauth2',
  providerId: 'github',  // Required for OAuth2
});
```

### Refresh Token

```typescript
await SocialLogin.refresh({
  provider: 'oauth2',
  options: {
    providerId: 'github',  // Required for OAuth2
  },
});
```

### OAuth2 Configuration Options

| Option | Type | Required | Description |
|--------|------|----------|-------------|
| `appId` | string | Yes | OAuth2 Client ID |
| `issuerUrl` | string | No* | OpenID Connect issuer URL for discovery (*Use this or an authorization endpoint) |
| `authorizationBaseUrl` / `authorizationEndpoint` | string | No* | Authorization endpoint URL aliases for the same setting (*Use one alias or `issuerUrl`) |
| `accessTokenEndpoint` / `tokenEndpoint` | string | No* | Token endpoint URL aliases for the same setting (*Required for code flow without `issuerUrl`) |
| `redirectUrl` | string | Yes | Callback URL for OAuth redirect |
| `responseType` | 'code' \| 'token' | No | OAuth flow type (default: 'code') |
| `pkceEnabled` | boolean | No | Enable PKCE (default: true) |
| `scope` | string | No | Default scopes to request |
| `resourceUrl` | string | No | URL to fetch user profile after auth |
| `additionalParameters` | Record<string, string> | No | Extra params for authorization URL |
| `additionalResourceHeaders` | Record<string, string> | No | Extra headers for resource request |
| `logoutUrl` | string | No | URL to open on logout |
| `androidUseCustomTabs` | boolean | No | Android-only: use Chrome Custom Tabs instead of WebView (default: false). Requires a deep-linkable `redirectUrl` |
| `logsEnabled` | boolean | No | Enable debug logging (default: false) |

### Platform-Specific Notes

**iOS**: Uses `ASWebAuthenticationSession` for secure authentication.

**Android**: Uses an embedded WebView by default. Set `androidUseCustomTabs: true` to use Chrome Custom Tabs instead (RFC 8252 / system browser). Custom Tabs require a custom-scheme or App Link `redirectUrl` with a matching intent filter in your app's `AndroidManifest.xml`, and `android:launchMode="singleTask"` (or `singleTop`) on the main activity so redirects arrive via `onNewIntent`.

**Web**: Opens a popup window for OAuth flow.

### Security Recommendations

1. **Always use PKCE** (`pkceEnabled: true`) for public clients
2. **Use authorization code flow** (`responseType: 'code'`) instead of implicit flow
3. **Store tokens securely** using [@capgo/capacitor-persistent-account](https://github.com/Cap-go/capacitor-persistent-account)
4. **Use HTTPS** for all endpoints and redirect URLs in production

## Generic OAuth / OIDC auth session (SSO)

Use `openAuthSession()` when your app already has an authorize URL (from your IdP, OutSystems, Keycloak, Azure AD, etc.) and you only need a **system browser session** that returns the **full redirect callback URL**. You keep token exchange and session management in your own code.

**Use case:** Enterprise SSO or OIDC where the login page URL is built server-side or with your SDK, and mobile must reuse the platform secure browser (Custom Tabs / `ASWebAuthenticationSession`) instead of an embedded WebView.

### Quick start

```typescript
import { SocialLogin } from '@capgo/capacitor-social-login';

const authorizeUrl =
  'https://login.example.com/oauth2/authorize?client_id=APP&redirect_uri=myapp%3A%2F%2Fauth%2Fcallback&response_type=code&state=xyz';

try {
  const { callbackURL } = await SocialLogin.openAuthSession({
    url: authorizeUrl,
    callbackURLScheme: 'myapp',
    prefersEphemeralSession: false, // iOS: allow shared SSO cookies when false
  });
  // callbackURL e.g. myapp://auth/callback?code=...&state=...
  const parsed = new URL(callbackURL.replace('myapp://', 'https://placeholder/'));
  const code = parsed.searchParams.get('code');
} catch (error) {
  if ((error as { code?: string }).code === 'USER_CANCELLED') {
    // user closed the browser tab or cancelled the sheet
  }
}
```

On **web**, host a small redirect page that posts the final URL to a `BroadcastChannel` (same pattern as `openSecureWindow()`). Default channel name for `openAuthSession` is `capgo-auth-session`.

### Platform setup

**iOS:** Register your callback URL scheme in `Info.plist` (`CFBundleURLTypes` / `CFBundleURLSchemes`). `callbackURLScheme` must match that scheme (without `://`).

**Android:** Add an intent filter on your main activity for the redirect URI scheme and host, and use `launchMode` `singleTask` or `singleTop` so the redirect arrives in `onNewIntent`:

```xml
<intent-filter>
  <action android:name="android.intent.action.VIEW" />
  <category android:name="android.intent.category.DEFAULT" />
  <category android:name="android.intent.category.BROWSABLE" />
  <data android:scheme="myapp" android:host="auth" android:pathPrefix="/callback" />
</intent-filter>
```

On **web**, the plugin opens the authorize URL in a **popup** via `window.open`. Call `openAuthSession()` from a **user gesture** (button click). Popup blockers must allow your origin, or the call fails immediately with an error about popups.

Host an HTTPS redirect page on the **same origin** as your app (BroadcastChannel only delivers to pages that share the app's origin). Register that URL with your IdP. The landing page can post `location.href` when the authorize URL includes the same `redirect_uri`, or post a `${callbackURLScheme}://...` string for prefix matching:

```html
<script>
  // Option A: post the HTTPS callback (works when redirect_uri is in the authorize URL)
  new BroadcastChannel('capgo-auth-session').postMessage(location.href);
  window.close();
</script>
```

See also [`openSecureWindow()`](#opensecurewindow) for the legacy option names (`authEndpoint`, `redirectUri`, `redirectedUri`).

## Troubleshooting


### Invalid Privacy Manifest (ITMS-91056)
If you get this error on App Store Connect:

> ITMS-91056: Invalid privacy manifest - The PrivacyInfo.xcprivacy file from the following path is invalid: ...

**How to fix:**
- Make sure your app's `PrivacyInfo.xcprivacy` is valid JSON, with only Apple-documented keys/values.
- Do not include a privacy manifest in the plugin, only in your app.

### Google Play Console AD_ID Permission Error

**Problem**: After submitting your app to Google Play, you receive this error:
```
Google Api Error: Invalid request - This release includes the com.google.android.gms.permission.AD_ID permission
but your declaration on Play Console says your app doesn't use advertising ID.
```

**Root Cause**: The Facebook SDK includes `AD_ID` and other advertising-related permissions.

**Solution**: If you're not using Facebook login, set `facebook: false` in your `capacitor.config.ts`:

```typescript
const config: CapacitorConfig = {
  plugins: {
    SocialLogin: {
      providers: {
        google: true,
        facebook: false,  // Completely excludes Facebook SDK and its permissions
        apple: true,
      },
    },
  },
};
```

Then run `npx cap sync`. The plugin uses stub classes instead of the real Facebook SDK, so no Facebook dependencies or permissions are included in your build.

### Google Sign-In `[28444] Developer console is not set up correctly` (Android)

On Android, this error comes from **Google Credential Manager** when the installed APK's signing certificate, package name, or `webClientId` does not match Google Cloud Console.

See [Android troubleshooting (Credential Manager, SHA-1, and Firebase)](#android-troubleshooting-credential-manager-sha-1-and-firebase) for the full checklist. After a failed login, filter Logcat for `GoogleProvider`, the plugin prints `package`, `signingSha1`, and `webClientId` to compare with your OAuth clients.

### Google Sign-In `[16] Account reauth failed` (Android)

Credential Manager returns this when re-authenticating a previously used Google account fails. It can affect a **subset of users** on the same app version.

The plugin automatically clears Credential Manager credential-selection state and retries once with the standard account picker. If login still fails for specific accounts, see the `[16] Account reauth failed` subsection under [Android troubleshooting](#android-troubleshooting-credential-manager-sha-1-and-firebase) (OAuth consent External vs Internal, test users, Family Link, Sign in with Google account setting).

### Google Sign-In with Family Link Supervised Accounts

**Problem**: When users try to sign in with Google accounts supervised by Family Link, login fails with:

```text
NoCredentialException: No credentials available
```

or, in some cases:

```text
[16] Account reauth failed
```

**Root Cause**: Family Link supervised accounts have different authentication requirements and may not work properly with certain Google Sign-In configurations.

**Solution**: 
When implementing Google Sign-In for apps that need to support Family Link accounts, use the following configuration:

```typescript
import { SocialLogin } from '@capacitor/social-login';

// For Family Link accounts, disable filtering by authorized accounts
await SocialLogin.login({
  provider: 'google',
  options: {
    style: 'bottom', // or 'standard'
    filterByAuthorizedAccounts: false, // Important for Family Link (default is false; set explicitly when using bottom UI)
    scopes: ['profile', 'email']
  }
});
```

**Key Points**:
- Do not set `filterByAuthorizedAccounts` to `true` when supporting Family Link accounts (default is `false`)
- The plugin will automatically retry with 'standard' style if 'bottom' style fails with NoCredentialException
- These options only affect Android; iOS handles Family Link accounts normally
- The error message will suggest disabling `filterByAuthorizedAccounts` if login fails

**Note**: Other apps like Listonic work with Family Link accounts because they use similar configurations. The default settings may be too restrictive for supervised accounts.

## Where to store access tokens?

You can use the [@capgo/capacitor-persistent-account](https://github.com/Cap-go/capacitor-persistent-account) plugin for this.

This plugin stores data in secure locations for native devices.

For Android, it will store data in Android's Account Manager, which provides system-level account management.
For iOS, it will store data in the Keychain, which is Apple's secure credential storage.

<!-- capgo-related-plugins:start -->
## Related Capgo Plugins

### Looking for a smaller, single-purpose plugin?

If you only need one isolated capability from this plugin without the full feature set:

- [`@capgo/capacitor-oauth`](https://github.com/Cap-go/capacitor-oauth) ([docs](https://capgo.app/docs/plugins/oauth/)) — Focused alternative if you only need Generic OAuth 2.0 & OpenID Connect (OIDC) authentication with PKCE, token refresh, and logout across iOS, Android, and Web. Zero social-provider SDKs or provider-toggle config when you only authenticate against OAuth 2.0 / OIDC providers (Okta, Auth0, Entra ID, Keycloak, Cognito), plus built-in OIDC `discoverConfiguration()`.

### Complementary Capgo plugins

- [`@capgo/capacitor-inappbrowser`](https://github.com/Cap-go/capacitor-inappbrowser) ([docs](https://capgo.app/docs/plugins/inappbrowser/)) — `openSecureWindow` (ASWebAuthenticationSession / Chrome Custom Tabs) for OAuth redirect flows. Use `capacitor-inappbrowser` when you also need full managed in-app WebViews, multi-window layering, script injection, proxy interception, or cookie/cache control.
- [`@capgo/capacitor-passkey`](https://github.com/Cap-go/capacitor-passkey) ([docs](https://capgo.app/docs/plugins/passkey/)) — Passwordless WebAuthn / Passkey registration and authentication with WebAuthn shim. Complements `capacitor-social-login` and `capacitor-oauth` for passwordless sign-in.
- [`@capgo/capacitor-firebase`](https://github.com/Cap-go/capacitor-firebase) ([docs](https://capgo.app/docs/plugins/firebase-app/)) — Social & OAuth2 login without Firebase Auth (`@capgo/capacitor-firebase-authentication`). Use when you want native Google/Apple/Facebook/OAuth2 login against your own backend without Firebase.
<!-- capgo-related-plugins:end -->

## API

<docgen-index>

* [`initialize(...)`](#initialize)
* [`login(...)`](#login)
* [`logout(...)`](#logout)
* [`isLoggedIn(...)`](#isloggedin)
* [`getAuthorizationCode(...)`](#getauthorizationcode)
* [`refresh(...)`](#refresh)
* [`refreshToken(...)`](#refreshtoken)
* [`handleRedirectCallback()`](#handleredirectcallback)
* [`decodeIdToken(...)`](#decodeidtoken)
* [`getAccessTokenExpirationDate(...)`](#getaccesstokenexpirationdate)
* [`isAccessTokenAvailable(...)`](#isaccesstokenavailable)
* [`isAccessTokenExpired(...)`](#isaccesstokenexpired)
* [`isRefreshTokenAvailable(...)`](#isrefreshtokenavailable)
* [`providerSpecificCall(...)`](#providerspecificcall)
* [`getPluginVersion()`](#getpluginversion)
* [`openSecureWindow(...)`](#opensecurewindow)
* [`openAuthSession(...)`](#openauthsession)
* [Interfaces](#interfaces)
* [Type Aliases](#type-aliases)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### initialize(...)

```typescript
initialize(options: InitializeOptions) => Promise<void>
```

Initialize the plugin

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code><a href="#initializeoptions">InitializeOptions</a></code> |

--------------------


### login(...)

```typescript
login<T extends "google" | "apple" | "facebook" | "twitter" | "linkedin" | "tiktok" | "anyoauth" | "oauth2" | "telegram">(options: Extract<LoginOptions, { provider: T; }>) => Promise<{ provider: T; result: ProviderResponseMap[T]; }>
```

Login with the selected provider

| Param         | Type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#extract">Extract</a>&lt;{ provider: 'facebook'; options: <a href="#facebookloginoptions">FacebookLoginOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'google'; options: <a href="#googleloginoptions">GoogleLoginOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'apple'; options: <a href="#appleprovideroptions">AppleProviderOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'twitter'; options: <a href="#twitterloginoptions">TwitterLoginOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'telegram'; options: <a href="#telegramloginoptions">TelegramLoginOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'linkedin'; options: <a href="#linkedinloginoptions">LinkedInLoginOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'tiktok'; options: <a href="#tiktokloginoptions">TikTokLoginOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'anyoauth'; options: <a href="#anyoauthloginoptions">AnyOAuthLoginOptions</a>; }, { provider: T; }&gt; \| <a href="#extract">Extract</a>&lt;{ provider: 'oauth2'; options: <a href="#oauth2loginoptions">OAuth2LoginOptions</a>; }, { provider: T; }&gt;</code> |

**Returns:** <code>Promise&lt;{ provider: T; result: ProviderResponseMap[T]; }&gt;</code>

--------------------


### logout(...)

```typescript
logout(options: { provider: 'apple' | 'google' | 'facebook' | 'twitter' | 'telegram' | 'linkedin' | 'tiktok' | 'anyoauth' | 'oauth2'; providerId?: string; clearCachedUserInfo?: boolean; }) => Promise<void>
```

Logout

| Param         | Type                                                                                                                                                                                             |
| ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **`options`** | <code>{ provider: 'google' \| 'apple' \| 'facebook' \| 'twitter' \| 'linkedin' \| 'tiktok' \| 'anyoauth' \| 'oauth2' \| 'telegram'; providerId?: string; clearCachedUserInfo?: boolean; }</code> |

--------------------


### isLoggedIn(...)

```typescript
isLoggedIn(options: isLoggedInOptions) => Promise<{ isLoggedIn: boolean; }>
```

IsLoggedIn

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code><a href="#isloggedinoptions">isLoggedInOptions</a></code> |

**Returns:** <code>Promise&lt;{ isLoggedIn: boolean; }&gt;</code>

--------------------


### getAuthorizationCode(...)

```typescript
getAuthorizationCode(options: AuthorizationCodeOptions) => Promise<AuthorizationCode>
```

Get the current authorization code

| Param         | Type                                                                          |
| ------------- | ----------------------------------------------------------------------------- |
| **`options`** | <code><a href="#authorizationcodeoptions">AuthorizationCodeOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#authorizationcode">AuthorizationCode</a>&gt;</code>

--------------------


### refresh(...)

```typescript
refresh(options: LoginOptions) => Promise<void>
```

Refresh the access token for the logged-in provider.

**Google Android refresh behavior:**
On Android, when the saved ID token is still valid and either no access token is stored or Google access
token validation succeeds within the timeout, `refresh()` resolves without updating either token. That
early return applies regardless of `skipAuthOnlyAuthorizationAfterSignIn`.
If validation fails or times out, `refresh()` continues even when a token remains stored; with
`skipAuthOnlyAuthorizationAfterSignIn: true` and default OIDC scopes, a successful credential refresh
then clears that access token without obtaining a new one.

**Google Android `hostedDomain`:**
With `hostedDomain` configured, if the saved tokens are still valid, `refresh()` resolves only
if the saved ID token's `hd` claim matches the configured domain. A missing or mismatched claim
causes rejection. If the tokens need refreshing, `refresh()` requests a new ID token from
Credential Manager and checks its `hd` claim instead. The email domain alone is insufficient.

**Google Offline Mode Limitation:**
This method is NOT supported when Google is initialized with `mode: 'offline'`.
Offline mode only returns `serverAuthCode` for backend token exchange, so token refresh must happen on your backend.
The plugin logs and rejects with a message explaining that you should send `serverAuthCode` to your backend,
refresh the Google tokens there, or switch to `mode: 'online'` for client-side refresh.

**Google Android `skipAuthOnlyAuthorizationAfterSignIn`:**
When initialize sets `google.skipAuthOnlyAuthorizationAfterSignIn: true` and only default OIDC scopes are
requested, a refresh that runs past the early return skips `AuthorizationClient.authorize()`, updates the
saved `idToken`, and clears any saved access token; no new access token is obtained. Enabling the option
does not clear a stored access token while the early return applies (validation succeeded or no token
stored). With default `false`, refresh still skips authorize on the early return when no access token is
stored but the ID token is valid.

**Google Web Limitation:**
On Web, Google `refresh()` is not implemented, even when using `mode: 'online'`.
Call `login()` again on Web to obtain a fresh token instead.

| Param         | Type                                                  |
| ------------- | ----------------------------------------------------- |
| **`options`** | <code><a href="#loginoptions">LoginOptions</a></code> |

--------------------


### refreshToken(...)

```typescript
refreshToken(options: RefreshTokenOptions) => Promise<OAuth2LoginResponse>
```

OAuth2 refresh-token helper (feature parity with Capawesome OAuth).

Scope:
- Applies to the built-in `oauth2` provider and the LinkedIn, TikTok and AnyOAuth convenience wrappers.
- Requires a token endpoint (either `accessTokenEndpoint`/`tokenEndpoint` or `issuerUrl` discovery).

Security note:
- This does not validate JWT signatures. It only exchanges/refreshes tokens.

If `refreshToken` is omitted, the plugin will attempt to use the stored refresh token (if available).

| Param         | Type                                                                |
| ------------- | ------------------------------------------------------------------- |
| **`options`** | <code><a href="#refreshtokenoptions">RefreshTokenOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#oauth2loginresponse">OAuth2LoginResponse</a>&gt;</code>

--------------------


### handleRedirectCallback()

```typescript
handleRedirectCallback() => Promise<LoginResult | null>
```

Web-only: handle the OAuth redirect callback and return the parsed result.

Notes:
- This is only meaningful on Web. iOS/Android implementations will reject.
- Intended for redirect-based flows (e.g. `oauth2` with `flow: 'redirect'`) where the page navigates away.
- LinkedIn convenience logins (`provider: 'linkedin'`, `flow: 'redirect'`) return `provider: 'linkedin'`.
  The same app used as `oauth2` with `providerId: 'linkedin'` keeps `provider: 'oauth2'`.
- AnyOAuth convenience logins (`provider: 'anyoauth'`, `flow: 'redirect'`) return `provider: 'anyoauth'`.
  The same app used as `oauth2` with `providerId: 'anyoauth'` keeps `provider: 'oauth2'`.

**Returns:** <code>Promise&lt;<a href="#loginresult">LoginResult</a> | null&gt;</code>

--------------------


### decodeIdToken(...)

```typescript
decodeIdToken(options: { idToken?: string; token?: string; }) => Promise<{ claims: Record<string, any>; }>
```

Decode a JWT (typically an OIDC ID token) into its claims.

Notes:
- Accepts both `idToken` and `token` to match common naming (Capawesome uses `token`).
- This does not validate the signature or issuer/audience. It only base64url-decodes the payload.

**`email_verified` semantics by provider (for account linking):**
- **Google** — ID token includes `email_verified` (boolean). When `true`, Google attests
  the user controls that email. Verify the JWT on your backend before trusting it.
- **Apple** — ID token includes `email_verified` (boolean). When `true`, Apple attests
  the user controls that email (including private relay). Verify the JWT on your backend.
- **Meta (Facebook)** — Limited Login OIDC tokens may include `email` but **do not**
  include `email_verified`. The presence of `email` is not the same guarantee as
  `email_verified: true` from Google or Apple. Do not link accounts by email across
  providers using Meta claims alone; perform your own email verification if needed.

| Param         | Type                                               |
| ------------- | -------------------------------------------------- |
| **`options`** | <code>{ idToken?: string; token?: string; }</code> |

**Returns:** <code>Promise&lt;{ claims: <a href="#record">Record</a>&lt;string, any&gt;; }&gt;</code>

--------------------


### getAccessTokenExpirationDate(...)

```typescript
getAccessTokenExpirationDate(options: { accessTokenExpirationDate: number; }) => Promise<{ date: string; }>
```

Convert an access token expiration timestamp (milliseconds since epoch) to an ISO date string.

This is a pure helper (feature parity with Capawesome OAuth) and does not depend on provider state.

| Param         | Type                                                |
| ------------- | --------------------------------------------------- |
| **`options`** | <code>{ accessTokenExpirationDate: number; }</code> |

**Returns:** <code>Promise&lt;{ date: string; }&gt;</code>

--------------------


### isAccessTokenAvailable(...)

```typescript
isAccessTokenAvailable(options: { accessToken: string | null; }) => Promise<{ isAvailable: boolean; }>
```

Check if an access token is available (non-empty).

This is a pure helper (feature parity with Capawesome OAuth) and does not depend on provider state.

| Param         | Type                                          |
| ------------- | --------------------------------------------- |
| **`options`** | <code>{ accessToken: string \| null; }</code> |

**Returns:** <code>Promise&lt;{ isAvailable: boolean; }&gt;</code>

--------------------


### isAccessTokenExpired(...)

```typescript
isAccessTokenExpired(options: { accessTokenExpirationDate: number; }) => Promise<{ isExpired: boolean; }>
```

Check if an access token is expired.

This is a pure helper (feature parity with Capawesome OAuth) and does not depend on provider state.

| Param         | Type                                                |
| ------------- | --------------------------------------------------- |
| **`options`** | <code>{ accessTokenExpirationDate: number; }</code> |

**Returns:** <code>Promise&lt;{ isExpired: boolean; }&gt;</code>

--------------------


### isRefreshTokenAvailable(...)

```typescript
isRefreshTokenAvailable(options: { refreshToken: string | null; }) => Promise<{ isAvailable: boolean; }>
```

Check if a refresh token is available (non-empty).

This is a pure helper (feature parity with Capawesome OAuth) and does not depend on provider state.

| Param         | Type                                           |
| ------------- | ---------------------------------------------- |
| **`options`** | <code>{ refreshToken: string \| null; }</code> |

**Returns:** <code>Promise&lt;{ isAvailable: boolean; }&gt;</code>

--------------------


### providerSpecificCall(...)

```typescript
providerSpecificCall<T extends ProviderSpecificCall>(options: { call: T; options: ProviderSpecificCallOptionsMap[T]; }) => Promise<ProviderSpecificCallResponseMap[T]>
```

Execute provider-specific calls

| Param         | Type                                                                  |
| ------------- | --------------------------------------------------------------------- |
| **`options`** | <code>{ call: T; options: ProviderSpecificCallOptionsMap[T]; }</code> |

**Returns:** <code>Promise&lt;ProviderSpecificCallResponseMap[T]&gt;</code>

--------------------


### getPluginVersion()

```typescript
getPluginVersion() => Promise<{ version: string; }>
```

Get the native Capacitor plugin version

**Returns:** <code>Promise&lt;{ version: string; }&gt;</code>

--------------------


### openSecureWindow(...)

```typescript
openSecureWindow(options: OpenSecureWindowOptions) => Promise<OpenSecureWindowResponse>
```

Opens a secured window for OAuth2 authentication.
For web, you should have the code in the redirected page to use a broadcast channel to send the redirected url to the app
Something like:
```html
&lt;html&gt;
&lt;head&gt;&lt;/head&gt;
&lt;body&gt;
&lt;script&gt;
  const searchParams = new URLSearchParams(location.search)
  if (searchParams.has("code")) {
    new BroadcastChannel("my-channel-name").postMessage(location.href);
    window.close();
  }
&lt;/script&gt;
&lt;/body&gt;
&lt;/html&gt;
```
For mobile, you should have a redirect uri that opens the app, something like: `myapp://oauth_callback/`
And make sure to register it in the app's info.plist:
```xml
&lt;key&gt;CFBundleURLTypes&lt;/key&gt;
&lt;array&gt;
   &lt;dict&gt;
      &lt;key&gt;CFBundleURLSchemes&lt;/key&gt;
      &lt;array&gt;
         &lt;string&gt;myapp&lt;/string&gt;
      &lt;/array&gt;
   &lt;/dict&gt;
&lt;/array&gt;
```
And in the AndroidManifest.xml file:
```xml
&lt;activity&gt;
   &lt;intent-filter&gt;
      &lt;action android:name="android.intent.action.VIEW" /&gt;
      &lt;category android:name="android.intent.category.DEFAULT" /&gt;
      &lt;category android:name="android.intent.category.BROWSABLE" /&gt;
      &lt;data android:host="oauth_callback" android:scheme="myapp" /&gt;
   &lt;/intent-filter&gt;
&lt;/activity&gt;
```

| Param         | Type                                                                        | Description                                 |
| ------------- | --------------------------------------------------------------------------- | ------------------------------------------- |
| **`options`** | <code><a href="#opensecurewindowoptions">OpenSecureWindowOptions</a></code> | - the options for the openSecureWindow call |

**Returns:** <code>Promise&lt;<a href="#opensecurewindowresponse">OpenSecureWindowResponse</a>&gt;</code>

--------------------


### openAuthSession(...)

```typescript
openAuthSession(options: OpenAuthSessionOptions) => Promise<OpenAuthSessionResult>
```

Opens a system auth session for generic OAuth/OIDC or enterprise SSO.

Use this when you build the authorize URL yourself (or your IdP SDK returns one) and only need
the plugin to run the secure browser flow and return the redirect callback URL. Exchange the
authorization code or tokens on your backend or with your own client logic.

**iOS/Android:** system browser session (`ASWebAuthenticationSession` / Chrome Custom Tabs).
**Web:** popup window plus `BroadcastChannel` (not a native browser session).

On user cancel or dismiss, the Promise rejects with `code === 'USER_CANCELLED'`.

| Param         | Type                                                                      | Description            |
| ------------- | ------------------------------------------------------------------------- | ---------------------- |
| **`options`** | <code><a href="#openauthsessionoptions">OpenAuthSessionOptions</a></code> | - auth session options |

**Returns:** <code>Promise&lt;<a href="#openauthsessionresult">OpenAuthSessionResult</a>&gt;</code>

--------------------


### Interfaces


#### InitializeOptions

| Prop           | Type                                                                                                                                                                                                                | Description                                                                                                                                                                                                                                                                                                                 |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`oauth2`**   | <code><a href="#record">Record</a>&lt;string, <a href="#oauth2providerconfig">OAuth2ProviderConfig</a>&gt;</code>                                                                                                   | OAuth2 provider configurations. Supports multiple providers by using a <a href="#record">Record</a> with provider IDs as keys.                                                                                                                                                                                              |
| **`telegram`** | <code>{ botId: string; redirectUrl?: string; origin?: string; requestAccess?: 'read' \| 'write'; languageCode?: string; }</code>                                                                                    | Telegram Login Widget configuration. Uses Telegram's OAuth widget (`oauth.telegram.org`), not standard OAuth2.                                                                                                                                                                                                              |
| **`linkedin`** | <code><a href="#linkedinproviderconfig">LinkedInProviderConfig</a></code>                                                                                                                                           | LinkedIn configuration. Convenience wrapper that maps to the OAuth2 provider using LinkedIn defaults.                                                                                                                                                                                                                       |
| **`tiktok`**   | <code><a href="#tiktokproviderconfig">TikTokProviderConfig</a></code>                                                                                                                                               | TikTok Login Kit configuration. Convenience wrapper that maps to the OAuth2 provider using TikTok defaults (`client_key`).                                                                                                                                                                                                  |
| **`anyoauth`** | <code><a href="#anyoauthproviderconfig">AnyOAuthProviderConfig</a></code>                                                                                                                                           | AnyOAuth configuration. Convenience wrapper that maps to the OAuth2 provider using AnyOAuth defaults (PKCE S256).                                                                                                                                                                                                           |
| **`twitter`**  | <code>{ clientId: string; redirectUrl: string; defaultScopes?: string[]; forceLogin?: boolean; audience?: string; }</code>                                                                                          |                                                                                                                                                                                                                                                                                                                             |
| **`facebook`** | <code>{ appId: string; clientToken?: string; locale?: string; }</code>                                                                                                                                              |                                                                                                                                                                                                                                                                                                                             |
| **`google`**   | <code>{ iOSClientId?: string; iOSServerClientId?: string; webClientId?: string; mode?: 'online' \| 'offline'; hostedDomain?: string; redirectUrl?: string; skipAuthOnlyAuthorizationAfterSignIn?: boolean; }</code> | Google Sign-In configuration. **Android `hostedDomain`:** When set, login uses the standard Sign in with Google UI (`options.style: 'bottom'` is overridden). Login rejects when `options.autoSelectEnabled` or `options.filterByAuthorizedAccounts` is `true` (Android only; see `hostedDomain` and `GoogleLoginOptions`). |
| **`apple`**    | <code>{ clientId?: string; redirectUrl?: string; useProperTokenExchange?: boolean; useBroadcastChannel?: boolean; }</code>                                                                                          |                                                                                                                                                                                                                                                                                                                             |


#### OAuth2ProviderConfig

Configuration for a single OAuth2 provider instance

| Prop                                       | Type                                                            | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | Default                      |
| ------------------------------------------ | --------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------- |
| **`appId`**                                | <code>string</code>                                             | The OAuth 2.0 client identifier (App ID / Client ID). Note: this configuration object is only used by the plugin's built-in `oauth2` provider (i.e. `SocialLogin.initialize({ oauth2: { ... } })`). It does not affect Google/Apple/Facebook/Twitter.                                                                                                                                                                                                                                                                                                                                                   |                              |
| **`clientId`**                             | <code>string</code>                                             | Alias for `appId` to match common OAuth/OIDC naming (`clientId`). If both are provided, `appId` takes precedence.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |                              |
| **`issuerUrl`**                            | <code>string</code>                                             | OpenID Connect issuer URL (enables discovery via `/.well-known/openid-configuration`). When set, you may omit explicit endpoints like `authorizationBaseUrl` and `accessTokenEndpoint`. Notes: - Explicit endpoints (authorization/token/logout) take precedence over discovered values. - Discovery is supported for `oauth2` on Web, iOS, and Android.                                                                                                                                                                                                                                                |                              |
| **`authorizationBaseUrl`**                 | <code>string</code>                                             | The base URL of the authorization endpoint                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |                              |
| **`authorizationEndpoint`**                | <code>string</code>                                             | Alias for `authorizationBaseUrl` (to match common OAuth/OIDC naming).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |                              |
| **`clientSecret`**                         | <code>string</code>                                             | OAuth 2.0 client secret for token requests (e.g., when exchanging the code). When provided, this value is sent using `clientSecretParamName` (default `client_secret`).                                                                                                                                                                                                                                                                                                                                                                                                                                 |                              |
| **`clientIdParamName`**                    | <code>string</code>                                             | Override the client identifier parameter name used for authorization and token requests. Some providers (e.g. TikTok) expect `client_key` instead of the default `client_id`.                                                                                                                                                                                                                                                                                                                                                                                                                           | <code>'client_id'</code>     |
| **`clientSecretParamName`**                | <code>string</code>                                             | Override the client secret parameter name used for token requests. Useful for providers that expect a different parameter name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | <code>'client_secret'</code> |
| **`accessTokenEndpoint`**                  | <code>string</code>                                             | The URL to exchange the authorization code for tokens Required for authorization code flow                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |                              |
| **`tokenEndpoint`**                        | <code>string</code>                                             | Alias for `accessTokenEndpoint` (to match common OAuth/OIDC naming).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |                              |
| **`redirectUrl`**                          | <code>string</code>                                             | Redirect URL that receives the OAuth callback                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |                              |
| **`resourceUrl`**                          | <code>string</code>                                             | Optional URL to fetch user profile/resource data after authentication The access token will be sent as Bearer token in the Authorization header                                                                                                                                                                                                                                                                                                                                                                                                                                                         |                              |
| **`responseType`**                         | <code>'code' \| 'token'</code>                                  | The OAuth response type - 'code': Authorization Code flow (recommended, requires accessTokenEndpoint) - 'token': Implicit flow (less secure, tokens returned directly)                                                                                                                                                                                                                                                                                                                                                                                                                                  | <code>'code'</code>          |
| **`pkceEnabled`**                          | <code>boolean</code>                                            | Enable PKCE (Proof Key for Code Exchange) Strongly recommended for public clients (mobile/web apps)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | <code>true</code>            |
| **`scope`**                                | <code>string \| string[]</code>                                 | Default scopes to request during authorization                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |                              |
| **`scopes`**                               | <code>string[]</code>                                           | Alias for `scope` using common naming (`scopes`). If both are provided, `scope` takes precedence.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |                              |
| **`additionalParameters`**                 | <code><a href="#record">Record</a>&lt;string, string&gt;</code> | Additional parameters to include in the authorization request                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |                              |
| **`loginHint`**                            | <code>string</code>                                             | Convenience option for OIDC `login_hint`. Equivalent to passing `additionalParameters.login_hint`.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |                              |
| **`prompt`**                               | <code>string</code>                                             | Convenience option for OAuth/OIDC `prompt`. Equivalent to passing `additionalParameters.prompt`.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |                              |
| **`additionalTokenParameters`**            | <code><a href="#record">Record</a>&lt;string, string&gt;</code> | Additional parameters to include in token requests (code exchange / refresh). Useful for providers that require non-standard parameters.                                                                                                                                                                                                                                                                                                                                                                                                                                                                |                              |
| **`additionalResourceHeaders`**            | <code><a href="#record">Record</a>&lt;string, string&gt;</code> | Additional headers to include when fetching the resource URL                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |                              |
| **`logoutUrl`**                            | <code>string</code>                                             | Custom logout URL for ending the session                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |                              |
| **`endSessionEndpoint`**                   | <code>string</code>                                             | Alias for `logoutUrl` to match OIDC naming (`endSessionEndpoint`).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |                              |
| **`postLogoutRedirectUrl`**                | <code>string</code>                                             | OIDC post logout redirect URL (sent as `post_logout_redirect_uri` when building the end-session URL).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |                              |
| **`additionalLogoutParameters`**           | <code><a href="#record">Record</a>&lt;string, string&gt;</code> | Additional parameters to include in logout / end-session URL.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |                              |
| **`iosPrefersEphemeralWebBrowserSession`** | <code>boolean</code>                                            | iOS-only: Whether to prefer an ephemeral browser session for ASWebAuthenticationSession. Defaults to true to match existing behavior in this plugin.                                                                                                                                                                                                                                                                                                                                                                                                                                                    |                              |
| **`iosPrefersEphemeralSession`**           | <code>boolean</code>                                            | Alias for `iosPrefersEphemeralWebBrowserSession` (to match Capawesome OAuth naming).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |                              |
| **`androidUseCustomTabs`**                 | <code>boolean</code>                                            | Android-only: Use Chrome Custom Tabs (system browser) instead of an embedded WebView for the authorization request. Custom Tabs follow RFC 8252 (OAuth 2.0 for Native Apps) and fix issues with brokered IdPs (Microsoft Entra Conditional Access / Authenticator, passkeys/WebAuthn, Google `disallowed_useragent`, SSO cookie sharing, password managers). Requires a custom-scheme or App Link `redirectUrl` with a matching intent filter in your app's `AndroidManifest.xml` (same setup as `openSecureWindow()` / Apple on Android). Defaults to `false` to preserve the historical WebView flow. | <code>false</code>           |
| **`logsEnabled`**                          | <code>boolean</code>                                            | Enable debug logging                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | <code>false</code>           |


#### LinkedInProviderConfig

LinkedIn provider configuration (convenience wrapper around the generic OAuth2 provider).

Uses the OAuth2 engine with LinkedIn defaults:
- Authorization URL: https://www.linkedin.com/oauth/v2/authorization
- Token URL: https://www.linkedin.com/oauth/v2/accessToken
- Resource URL: https://api.linkedin.com/v2/userinfo
- Default scopes: `openid profile email`

| Prop               | Type                | Description                                                                                                                                                            |
| ------------------ | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`clientId`**     | <code>string</code> | LinkedIn Client ID from the LinkedIn Developer Portal.                                                                                                                 |
| **`redirectUrl`**  | <code>string</code> | Redirect URL that receives the OAuth callback. Must match a redirect URL configured in the LinkedIn Developer Portal.                                                  |
| **`clientSecret`** | <code>string</code> | LinkedIn Client Secret. Prefer exchanging the authorization code on a backend when possible. Needed for confidential clients that do not use PKCE-only token exchange. |


#### TikTokProviderConfig

TikTok Login Kit configuration (convenience wrapper around the generic OAuth2 provider).

Uses TikTok OAuth 2.0 endpoints and `client_key` instead of `client_id`.

| Prop               | Type                            | Description                                                                                                                                                                                                                                               | Default                          |
| ------------------ | ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------- |
| **`clientKey`**    | <code>string</code>             | TikTok client key (also known as app key).                                                                                                                                                                                                                |                                  |
| **`redirectUrl`**  | <code>string</code>             | Redirect URL registered in your TikTok developer app.                                                                                                                                                                                                     |                                  |
| **`clientSecret`** | <code>string</code>             | TikTok client secret. Optional. When set, the plugin includes it on token and refresh requests. On web this value is stored with the OAuth2 config. Login always exchanges the authorization code in the plugin; the raw code is not returned to the app. |                                  |
| **`scopes`**       | <code>string[]</code>           | Scopes to request during login. Arrays are sent as a comma-separated string (TikTok Login Kit).                                                                                                                                                           | <code>['user.info.basic']</code> |
| **`scope`**        | <code>string \| string[]</code> | Alias for `scopes`.                                                                                                                                                                                                                                       |                                  |
| **`pkceEnabled`**  | <code>boolean</code>            | Toggle PKCE usage during the authorization code flow.                                                                                                                                                                                                     | <code>true</code>                |
| **`logsEnabled`**  | <code>boolean</code>            | Enable verbose debug logging for the TikTok OAuth2 flow.                                                                                                                                                                                                  | <code>false</code>               |


#### AnyOAuthProviderConfig

AnyOAuth configuration (convenience wrapper around the generic OAuth2 provider).

AnyOAuth is an OAuth 2.0 broker for Google, GitHub and passwordless email.
Uses the OAuth2 engine with PKCE S256 and these defaults:
- Authorization URL: https://api.anyoauth.com/authorize
- Token URL: https://api.anyoauth.com/v1/token
- Resource URL: https://api.anyoauth.com/v1/profile
- Default scope: `profile`

| Prop               | Type                                         | Description                                               | Default               |
| ------------------ | -------------------------------------------- | --------------------------------------------------------- | --------------------- |
| **`clientId`**     | <code>string</code>                          | AnyOAuth client ID.                                       |                       |
| **`redirectUrl`**  | <code>string</code>                          | Redirect URL that receives the OAuth callback.            |                       |
| **`provider`**     | <code>'google' \| 'github' \| 'email'</code> | Upstream provider AnyOAuth should use for this login.     | <code>'google'</code> |
| **`clientSecret`** | <code>string</code>                          | Optional client secret (public PKCE clients can omit it). |                       |


#### FacebookLoginResponse

| Prop                 | Type                                                                                                                                                                                                                                                                                                                                                            | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | Since |
| -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`accessToken`**    | <code><a href="#accesstoken">AccessToken</a> \| null</code>                                                                                                                                                                                                                                                                                                     |                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |       |
| **`isLimitedLogin`** | <code>boolean</code>                                                                                                                                                                                                                                                                                                                                            | Whether Facebook Limited Login was used for this session. When `true`, `accessToken` is not valid for Graph API calls (Facebook error 190). Validate `idToken` on your backend instead, or call `facebook#requestTracking` and log in again after ATT is granted.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 8.4.0 |
| **`idToken`**        | <code>string \| null</code>                                                                                                                                                                                                                                                                                                                                     | OpenID Connect ID token (JWT) from Meta Limited Login (iOS native, when available). **Not equivalent to Google/Apple `email_verified`:** Meta's OIDC token may include an `email` claim (when the `email` permission is granted) but does **not** publish an `email_verified` claim like Google or Apple. Meta documents the value as the user's primary account email, not as an OIDC-verified email assertion. On Android and Web this is usually `null` (Graph API access token flow instead). Validate signature, `iss` (`https://www.facebook.com` or `https://limited.facebook.com`), `aud`, `exp`, and nonce on your backend. Do not infer `email_verified: true` from the presence of `email` alone when linking accounts across providers. |       |
| **`profile`**        | <code>{ userID: string; email: string \| null; friendIDs: string[]; birthday: string \| null; ageRange: { min?: number; max?: number; } \| null; gender: string \| null; location: { id: string; name: string; } \| null; hometown: { id: string; name: string; } \| null; profileURL: string \| null; name: string \| null; imageURL: string \| null; }</code> |                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |       |


#### AccessToken

| Prop                      | Type                  |
| ------------------------- | --------------------- |
| **`applicationId`**       | <code>string</code>   |
| **`declinedPermissions`** | <code>string[]</code> |
| **`expires`**             | <code>string</code>   |
| **`isExpired`**           | <code>boolean</code>  |
| **`lastRefresh`**         | <code>string</code>   |
| **`permissions`**         | <code>string[]</code> |
| **`token`**               | <code>string</code>   |
| **`tokenType`**           | <code>string</code>   |
| **`refreshToken`**        | <code>string</code>   |
| **`userId`**              | <code>string</code>   |


#### GoogleLoginResponseOnline

| Prop               | Type                                                                                                                                                               | Description                                                                                                                                                                                                                                                                                                                |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`accessToken`**  | <code><a href="#accesstoken">AccessToken</a> \| null</code>                                                                                                        | OAuth access token for Google APIs. May be `null` on Android when AuthorizationClient does not return an access token, or when `skipAuthOnlyAuthorizationAfterSignIn` is enabled during initialize (opt-in). Use `idToken` for user authentication; request additional Google API scopes when an access token is required. |
| **`idToken`**      | <code>string \| null</code>                                                                                                                                        | OpenID Connect ID token (JWT). Includes an `email_verified` claim when the `email` scope is granted. Use `SocialLogin.decodeIdToken({ idToken })` to read claims on the client, but always verify the token signature, `iss`, `aud`, and `exp` on your backend before trusting `email_verified` for account linking.       |
| **`profile`**      | <code>{ email: string \| null; familyName: string \| null; givenName: string \| null; id: string \| null; name: string \| null; imageUrl: string \| null; }</code> |                                                                                                                                                                                                                                                                                                                            |
| **`responseType`** | <code>'online'</code>                                                                                                                                              |                                                                                                                                                                                                                                                                                                                            |


#### GoogleLoginResponseOffline

| Prop                 | Type                   |
| -------------------- | ---------------------- |
| **`serverAuthCode`** | <code>string</code>    |
| **`responseType`**   | <code>'offline'</code> |


#### AppleProviderResponse

| Prop                    | Type                                                                                                         | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------- | ------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`accessToken`**       | <code><a href="#accesstoken">AccessToken</a> \| null</code>                                                  | Access token from Apple                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| **`idToken`**           | <code>string \| null</code>                                                                                  | Identity token (JWT) from Apple. Includes standard OIDC claims such as `sub`, `email` (when granted), and `email_verified` (boolean). Apple sets `email_verified` to `true` when it attests the user controls the email (including Hide My Email relay addresses). Use `SocialLogin.decodeIdToken({ idToken })` to read claims on the client, but verify the token signature, `iss`, `aud`, and `exp` on your backend before trusting `email_verified` for account linking. |
| **`profile`**           | <code>{ user: string; email: string \| null; givenName: string \| null; familyName: string \| null; }</code> | User profile information                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| **`authorizationCode`** | <code>string</code>                                                                                          | Authorization code for proper token exchange (when useProperTokenExchange is enabled)                                                                                                                                                                                                                                                                                                                                                                                       |


#### TwitterLoginResponse

| Prop               | Type                                                        |
| ------------------ | ----------------------------------------------------------- |
| **`accessToken`**  | <code><a href="#accesstoken">AccessToken</a> \| null</code> |
| **`refreshToken`** | <code>string \| null</code>                                 |
| **`scope`**        | <code>string[]</code>                                       |
| **`tokenType`**    | <code>'bearer'</code>                                       |
| **`expiresIn`**    | <code>number \| null</code>                                 |
| **`profile`**      | <code><a href="#twitterprofile">TwitterProfile</a></code>   |


#### TwitterProfile

| Prop                  | Type                        |
| --------------------- | --------------------------- |
| **`id`**              | <code>string</code>         |
| **`username`**        | <code>string</code>         |
| **`name`**            | <code>string \| null</code> |
| **`profileImageUrl`** | <code>string \| null</code> |
| **`verified`**        | <code>boolean</code>        |
| **`email`**           | <code>string \| null</code> |


#### TelegramLoginResponse

| Prop                | Type                                                        | Description                                                  |
| ------------------- | ----------------------------------------------------------- | ------------------------------------------------------------ |
| **`profile`**       | <code><a href="#telegramprofile">TelegramProfile</a></code> |                                                              |
| **`authDate`**      | <code>number</code>                                         | Unix timestamp (seconds) when the user authorized the login. |
| **`hash`**          | <code>string</code>                                         | Telegram-provided hash for server-side verification.         |
| **`requestAccess`** | <code>'read' \| 'write'</code>                              | Requested access level that was used for this login.         |


#### TelegramProfile

| Prop            | Type                        |
| --------------- | --------------------------- |
| **`id`**        | <code>string</code>         |
| **`firstName`** | <code>string</code>         |
| **`lastName`**  | <code>string \| null</code> |
| **`username`**  | <code>string \| null</code> |
| **`photoUrl`**  | <code>string \| null</code> |


#### OAuth2LoginResponse

| Prop               | Type                                                                     | Description                                                                                                    |
| ------------------ | ------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------- |
| **`providerId`**   | <code>string</code>                                                      | The provider ID that was used for this login                                                                   |
| **`accessToken`**  | <code><a href="#accesstoken">AccessToken</a> \| null</code>              | The access token received from the OAuth provider                                                              |
| **`idToken`**      | <code>string \| null</code>                                              | The ID token (JWT) if provided by the OAuth server (e.g., OpenID Connect)                                      |
| **`refreshToken`** | <code>string \| null</code>                                              | The refresh token if provided (requires appropriate scope like offline_access)                                 |
| **`resourceData`** | <code><a href="#record">Record</a>&lt;string, unknown&gt; \| null</code> | Resource data fetched from resourceUrl if configured Contains the raw JSON response from the resource endpoint |
| **`scope`**        | <code>string[]</code>                                                    | The scopes that were granted                                                                                   |
| **`tokenType`**    | <code>string</code>                                                      | Token type (usually 'bearer')                                                                                  |
| **`expiresIn`**    | <code>number \| null</code>                                              | Token expiration time in seconds                                                                               |


#### FacebookLoginOptions

| Prop               | Type                  | Description      | Default            |
| ------------------ | --------------------- | ---------------- | ------------------ |
| **`permissions`**  | <code>string[]</code> | Permissions      |                    |
| **`limitedLogin`** | <code>boolean</code>  | Is Limited Login | <code>false</code> |
| **`nonce`**        | <code>string</code>   | Nonce            |                    |


#### GoogleLoginOptions

| Prop                             | Type                                                                                                         | Description                                                                                                                                                                                                                                                                                                                                             | Default                 | Since  |
| -------------------------------- | ------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------- | ------ |
| **`scopes`**                     | <code>string[]</code>                                                                                        | Specifies the scopes required for accessing Google APIs The default is defined in the configuration.                                                                                                                                                                                                                                                    |                         |        |
| **`nonce`**                      | <code>string</code>                                                                                          | Nonce. On iOS, a login with a nonce always shows the Google sign-in instead of restoring the previous sign-in: a restored ID token was minted without this nonce, so a backend that verifies it (for example Supabase `signInWithIdToken`) would reject the token.                                                                                      |                         |        |
| **`forceRefreshToken`**          | <code>boolean</code>                                                                                         | Force refresh token (only for Android)                                                                                                                                                                                                                                                                                                                  | <code>false</code>      |        |
| **`forcePrompt`**                | <code>boolean</code>                                                                                         | Force account selection prompt (iOS)                                                                                                                                                                                                                                                                                                                    | <code>false</code>      |        |
| **`style`**                      | <code>'bottom' \| 'standard'</code>                                                                          | Google sign-in UI layout (Android only). When `initialize({ google: { hostedDomain } })` is set, Android forces `standard` for login (see `hostedDomain` on the Google provider config). `bottom` cannot apply the hosted-domain filter in this plugin.                                                                                                 | <code>'standard'</code> |        |
| **`filterByAuthorizedAccounts`** | <code>boolean</code>                                                                                         | Filter by authorized accounts (Android only) Only show accounts that have previously been used to sign in to the app. This option is only available for the `bottom` style. When a hosted domain is configured in `initialize`, login rejects if this is `true` (Android only). Note: For Family Link supervised accounts, this should be set to false. | <code>false</code>      |        |
| **`autoSelectEnabled`**          | <code>boolean</code>                                                                                         | Auto select enabled (Android only) Automatically select the account if only one Google account is available. This option is only available for the `bottom` style. When a hosted domain is configured in `initialize`, login rejects if this is `true` (Android only).                                                                                  | <code>false</code>      |        |
| **`prompt`**                     | <code>'none' \| 'consent' \| 'select_account' \| 'consent select_account' \| 'select_account consent'</code> | Prompt parameter for Google OAuth (Web only)                                                                                                                                                                                                                                                                                                            |                         | 7.12.0 |


#### AppleProviderOptions

| Prop                      | Type                  | Description                                   | Default            |
| ------------------------- | --------------------- | --------------------------------------------- | ------------------ |
| **`scopes`**              | <code>string[]</code> | Scopes                                        |                    |
| **`nonce`**               | <code>string</code>   | Nonce                                         |                    |
| **`state`**               | <code>string</code>   | State                                         |                    |
| **`useBroadcastChannel`** | <code>boolean</code>  | Use Broadcast Channel for authentication flow | <code>false</code> |


#### TwitterLoginOptions

| Prop               | Type                  | Description                                                                                                                             |
| ------------------ | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| **`scopes`**       | <code>string[]</code> | Additional scopes to request during login. If omitted the plugin falls back to the default scopes configured during initialization.     |
| **`state`**        | <code>string</code>   | Provide a custom OAuth state value. When not provided the plugin generates a cryptographically random value.                            |
| **`codeVerifier`** | <code>string</code>   | Provide a pre-computed PKCE code verifier (mostly used for testing). When omitted the plugin generates a secure verifier automatically. |
| **`redirectUrl`**  | <code>string</code>   | Override the redirect URI for a single login call. Useful when the same app supports multiple callback URLs per platform.               |
| **`forceLogin`**   | <code>boolean</code>  | Force the consent screen on every attempt, maps to `force_login=true`.                                                                  |


#### TelegramLoginOptions

| Prop                | Type                           | Description                                                                                                                                                                     | Default              |
| ------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------- |
| **`redirectUrl`**   | <code>string</code>            | Override the redirect URL for this login attempt. Defaults to the redirect configured during initialize(). Required on iOS/Android when initialize() did not set `redirectUrl`. |                      |
| **`state`**         | <code>string</code>            | Optional state parameter for CSRF protection. If omitted, a secure random value is generated automatically.                                                                     |                      |
| **`requestAccess`** | <code>'read' \| 'write'</code> | Override requested access level for this login. Defaults to the value configured during initialize().                                                                           | <code>'write'</code> |


#### OAuth2LoginOptions

| Prop                       | Type                                                            | Description                                                                                                                                                                                                                                                                                                                                                            | Default              |
| -------------------------- | --------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------- |
| **`providerId`**           | <code>string</code>                                             | The provider ID as configured in initialize() This is required to identify which OAuth2 provider to use                                                                                                                                                                                                                                                                |                      |
| **`scope`**                | <code>string \| string[]</code>                                 | Override the scopes for this login request If not provided, uses the scopes from initialization                                                                                                                                                                                                                                                                        |                      |
| **`scopes`**               | <code>string[]</code>                                           | Alias for `scope` using common naming (`scopes`). If both are provided, `scope` takes precedence.                                                                                                                                                                                                                                                                      |                      |
| **`state`**                | <code>string</code>                                             | Custom state parameter for CSRF protection If not provided, a random value is generated                                                                                                                                                                                                                                                                                |                      |
| **`codeVerifier`**         | <code>string</code>                                             | Override PKCE code verifier (for testing purposes) If not provided, a secure random verifier is generated                                                                                                                                                                                                                                                              |                      |
| **`redirectUrl`**          | <code>string</code>                                             | Override redirect URL for this login request                                                                                                                                                                                                                                                                                                                           |                      |
| **`additionalParameters`** | <code><a href="#record">Record</a>&lt;string, string&gt;</code> | Additional parameters to add to the authorization URL                                                                                                                                                                                                                                                                                                                  |                      |
| **`loginHint`**            | <code>string</code>                                             | Convenience option for OIDC `login_hint`. Equivalent to passing `additionalParameters.login_hint`.                                                                                                                                                                                                                                                                     |                      |
| **`prompt`**               | <code>string</code>                                             | Convenience option for OAuth/OIDC `prompt`. Equivalent to passing `additionalParameters.prompt`.                                                                                                                                                                                                                                                                       |                      |
| **`flow`**                 | <code>'popup' \| 'redirect'</code>                              | Web-only (OAuth2-based providers: `oauth2`, `linkedin`, `tiktok`, `anyoauth`): Use a full-page redirect instead of a popup window. When using `redirect`, the promise returned by `login()` will not resolve because the page navigates away. After the redirect lands back in your app, call `SocialLogin.handleRedirectCallback()` on that page to parse the result. | <code>'popup'</code> |


#### TikTokLoginOptions

| Prop               | Type                            | Description                                            |
| ------------------ | ------------------------------- | ------------------------------------------------------ |
| **`scopes`**       | <code>string[]</code>           | Optional scopes to override the initialization scopes. |
| **`scope`**        | <code>string \| string[]</code> | Alias for `scopes`.                                    |
| **`state`**        | <code>string</code>             | Custom state parameter for CSRF protection.            |
| **`codeVerifier`** | <code>string</code>             | Custom PKCE code verifier (mostly for testing).        |
| **`redirectUrl`**  | <code>string</code>             | Override redirect URL for this login request.          |


#### isLoggedInOptions

| Prop             | Type                                                                                                                          | Description                                                           |
| ---------------- | ----------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------- |
| **`provider`**   | <code>'google' \| 'apple' \| 'facebook' \| 'twitter' \| 'linkedin' \| 'tiktok' \| 'anyoauth' \| 'oauth2' \| 'telegram'</code> | Provider                                                              |
| **`providerId`** | <code>string</code>                                                                                                           | Provider ID for OAuth2 providers (required when provider is 'oauth2') |


#### AuthorizationCode

| Prop              | Type                | Description  |
| ----------------- | ------------------- | ------------ |
| **`jwt`**         | <code>string</code> | Jwt          |
| **`accessToken`** | <code>string</code> | Access Token |


#### AuthorizationCodeOptions

| Prop             | Type                                                                                                            | Description                                                           |
| ---------------- | --------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------- |
| **`provider`**   | <code>'google' \| 'apple' \| 'facebook' \| 'twitter' \| 'linkedin' \| 'tiktok' \| 'anyoauth' \| 'oauth2'</code> | Provider                                                              |
| **`providerId`** | <code>string</code>                                                                                             | Provider ID for OAuth2 providers (required when provider is 'oauth2') |


#### FacebookGetProfileResponse

| Prop          | Type                                                                                                                                                                                                                                                                                               | Description           |
| ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------- |
| **`profile`** | <code>{ [key: string]: any; id: string \| null; name: string \| null; email: string \| null; first_name: string \| null; last_name: string \| null; picture?: { data: { height: number \| null; is_silhouette: boolean \| null; url: string \| null; width: number \| null; }; } \| null; }</code> | Facebook profile data |


#### FacebookRequestTrackingResponse

| Prop         | Type                                                                     | Description                       |
| ------------ | ------------------------------------------------------------------------ | --------------------------------- |
| **`status`** | <code>'authorized' \| 'denied' \| 'notDetermined' \| 'restricted'</code> | App tracking authorization status |


#### GoogleCreateRestoreCredentialResponse

Response from `google#createRestoreCredential`.

Send `responseJson` to your server to complete restore key registration (same as passkey creation).

| Prop               | Type                | Description                                                               |
| ------------------ | ------------------- | ------------------------------------------------------------------------- |
| **`responseJson`** | <code>string</code> | Public key credential registration response JSON from Credential Manager. |


#### GoogleGetRestoreCredentialResponse

Response from `google#getRestoreCredential`.

Send `responseJson` to your server to sign the user in (same server path as passkey authentication).

| Prop               | Type                | Description                                                              |
| ------------------ | ------------------- | ------------------------------------------------------------------------ |
| **`responseJson`** | <code>string</code> | Restore credential authentication response JSON from Credential Manager. |


#### GoogleClearRestoreCredentialResponse

Response from `google#clearRestoreCredential`.

| Prop          | Type                 | Description                                                          |
| ------------- | -------------------- | -------------------------------------------------------------------- |
| **`cleared`** | <code>boolean</code> | Whether the restore credential clear request completed successfully. |


#### FacebookGetProfileOptions

| Prop         | Type                  | Description                               | Default                                         |
| ------------ | --------------------- | ----------------------------------------- | ----------------------------------------------- |
| **`fields`** | <code>string[]</code> | Fields to retrieve from Facebook profile. | <code>['id', 'name', 'email', 'picture']</code> |


#### GoogleCreateRestoreCredentialOptions

Options for `providerSpecificCall` with `google#createRestoreCredential`.

Android-only. Creates a Restore Credential (restore key) via Credential Manager after the user
signs in. Your backend must supply WebAuthn PublicKeyCredentialCreationOptionsJSON (the same
FIDO2/passkey registration flow used for passkeys).

| Prop                       | Type                 | Description                                                                                                                                                                                                                                                                          | Default           |
| -------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------- |
| **`requestJson`**          | <code>string</code>  | Credential creation options from your server in WebAuthn PublicKeyCredentialCreationOptionsJSON format.                                                                                                                                                                              |                   |
| **`isCloudBackupEnabled`** | <code>boolean</code> | When `true` (default), the restore key is backed up to the cloud when the user has backup and end-to-end encryption (e.g. screen lock) enabled. If cloud backup creation fails with `E2eeUnavailableException` on Android, the plugin automatically retries with local-only storage. | <code>true</code> |


#### GoogleGetRestoreCredentialOptions

Options for `providerSpecificCall` with `google#getRestoreCredential`.

Android-only. Retrieves a Restore Credential silently (e.g. on first launch on a new device or from
BackupAgent `onRestoreFinished`). Your backend must supply WebAuthn authentication request JSON.

| Prop              | Type                | Description                                                                         |
| ----------------- | ------------------- | ----------------------------------------------------------------------------------- |
| **`requestJson`** | <code>string</code> | Credential request options from your server (WebAuthn authentication request JSON). |


#### OpenSecureWindowResponse

| Prop                | Type                | Description                             |
| ------------------- | ------------------- | --------------------------------------- |
| **`redirectedUri`** | <code>string</code> | The result of the openSecureWindow call |


#### OpenSecureWindowOptions

| Prop                       | Type                | Description                                                                                                                                                     |
| -------------------------- | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`authEndpoint`**         | <code>string</code> | The endpoint to open                                                                                                                                            |
| **`redirectUri`**          | <code>string</code> | The redirect URI to use for the openSecureWindow call. This will be checked to make sure it matches the redirect URI after the window finishes the redirection. |
| **`broadcastChannelName`** | <code>string</code> | The name of the broadcast channel to listen to, relevant only for web                                                                                           |


#### OpenAuthSessionResult

| Prop              | Type                | Description                                                                                                                         |
| ----------------- | ------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| **`callbackURL`** | <code>string</code> | Full redirect URI returned by the identity provider, including query or fragment (e.g. `myapp://auth/callback?code=...&state=...`). |


#### OpenAuthSessionOptions

| Prop                          | Type                 | Description                                                                                                                                                                                                                                                                                                                         | Default                           |
| ----------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------- |
| **`url`**                     | <code>string</code>  | Authorization or login URL to open in the system browser session (OAuth/OIDC authorize endpoint, SSO login page, etc.).                                                                                                                                                                                                             |                                   |
| **`callbackURLScheme`**       | <code>string</code>  | Custom URL scheme that receives the redirect (without `://`). Must match the scheme in your registered redirect URI and native URL handler (iOS/Android). On Web, the plugin also accepts HTTPS redirect URLs when `redirect_uri` is present in `url`, or messages prefixed with `${callbackURLScheme}://` on the BroadcastChannel. |                                   |
| **`prefersEphemeralSession`** | <code>boolean</code> | iOS-only: prefer an ephemeral `ASWebAuthenticationSession` (no shared cookies with Safari). Defaults to `false` so SSO cookies in the system browser can be reused.                                                                                                                                                                 |                                   |
| **`broadcastChannelName`**    | <code>string</code>  | Web-only: `BroadcastChannel` name used by the redirect page to post the callback URL back to the app.                                                                                                                                                                                                                               | <code>'capgo-auth-session'</code> |


### Type Aliases


#### Record

Construct a type with a set of properties K of type T

<code>{ [P in K]: T; }</code>


#### ProviderResponseMap

<code>{ facebook: <a href="#facebookloginresponse">FacebookLoginResponse</a>; google: <a href="#googleloginresponse">GoogleLoginResponse</a>; apple: <a href="#appleproviderresponse">AppleProviderResponse</a>; twitter: <a href="#twitterloginresponse">TwitterLoginResponse</a>; telegram: <a href="#telegramloginresponse">TelegramLoginResponse</a>; linkedin: <a href="#linkedinloginresponse">LinkedInLoginResponse</a>; tiktok: <a href="#tiktokloginresponse">TikTokLoginResponse</a>; anyoauth: <a href="#anyoauthloginresponse">AnyOAuthLoginResponse</a>; oauth2: <a href="#oauth2loginresponse">OAuth2LoginResponse</a>; }</code>


#### GoogleLoginResponse

<code><a href="#googleloginresponseonline">GoogleLoginResponseOnline</a> | <a href="#googleloginresponseoffline">GoogleLoginResponseOffline</a></code>


#### LinkedInLoginResponse

LinkedIn login response (returned when using the LinkedIn convenience API).

<code><a href="#oauth2loginresponse">OAuth2LoginResponse</a></code>


#### TikTokLoginResponse

TikTok login response (same shape as generic OAuth2).

<code><a href="#oauth2loginresponse">OAuth2LoginResponse</a></code>


#### AnyOAuthLoginResponse

AnyOAuth login response (same shape as generic OAuth2).

<code><a href="#oauth2loginresponse">OAuth2LoginResponse</a></code>


#### LoginOptions

<code>{ provider: 'facebook'; options: <a href="#facebookloginoptions">FacebookLoginOptions</a>; } | { provider: 'google'; options: <a href="#googleloginoptions">GoogleLoginOptions</a>; } | { provider: 'apple'; options: <a href="#appleprovideroptions">AppleProviderOptions</a>; } | { provider: 'twitter'; options: <a href="#twitterloginoptions">TwitterLoginOptions</a>; } | { provider: 'telegram'; options: <a href="#telegramloginoptions">TelegramLoginOptions</a>; } | { provider: 'linkedin'; options: <a href="#linkedinloginoptions">LinkedInLoginOptions</a>; } | { provider: 'tiktok'; options: <a href="#tiktokloginoptions">TikTokLoginOptions</a>; } | { provider: 'anyoauth'; options: <a href="#anyoauthloginoptions">AnyOAuthLoginOptions</a>; } | { provider: 'oauth2'; options: <a href="#oauth2loginoptions">OAuth2LoginOptions</a>; }</code>


#### LinkedInLoginOptions

LinkedIn login options (maps to the OAuth2 provider internally).
`providerId` is set to `linkedin` automatically.

<code><a href="#omit">Omit</a>&lt;<a href="#oauth2loginoptions">OAuth2LoginOptions</a>, 'providerId'&gt;</code>


#### Omit

Construct a type with the properties of T except for those in type K.

<code><a href="#pick">Pick</a>&lt;T, <a href="#exclude">Exclude</a>&lt;keyof T, K&gt;&gt;</code>


#### Pick

From T, pick a set of properties whose keys are in the union K

<code>{ [P in K]: T[P]; }</code>


#### Exclude

<a href="#exclude">Exclude</a> from T those types that are assignable to U

<code>T extends U ? never : T</code>


#### AnyOAuthLoginOptions

AnyOAuth login options (maps to the OAuth2 provider internally).
`providerId` is set to `anyoauth` automatically.

<code><a href="#omit">Omit</a>&lt;<a href="#oauth2loginoptions">OAuth2LoginOptions</a>, 'providerId'&gt;</code>


#### Extract

<a href="#extract">Extract</a> from T those types that are assignable to U

<code>T extends U ? T : never</code>


#### RefreshTokenOptions

Options for `refreshToken()`.
`providerId` is required for generic `oauth2` and ignored for LinkedIn, TikTok and AnyOAuth.

<code>{ provider: 'oauth2'; providerId: string; refreshToken?: string; additionalParameters?: <a href="#record">Record</a>&lt;string, string&gt;; } | { provider: 'linkedin'; providerId?: string; refreshToken?: string; additionalParameters?: <a href="#record">Record</a>&lt;string, string&gt;; } | { provider: 'tiktok'; providerId?: string; refreshToken?: string; additionalParameters?: <a href="#record">Record</a>&lt;string, string&gt;; } | { provider: 'anyoauth'; providerId?: string; refreshToken?: string; additionalParameters?: <a href="#record">Record</a>&lt;string, string&gt;; }</code>


#### LoginResult

<code>{ provider: 'facebook'; result: <a href="#facebookloginresponse">FacebookLoginResponse</a>; } | { provider: 'google'; result: <a href="#googleloginresponse">GoogleLoginResponse</a>; } | { provider: 'apple'; result: <a href="#appleproviderresponse">AppleProviderResponse</a>; } | { provider: 'twitter'; result: <a href="#twitterloginresponse">TwitterLoginResponse</a>; } | { provider: 'telegram'; result: <a href="#telegramloginresponse">TelegramLoginResponse</a>; } | { provider: 'linkedin'; result: <a href="#linkedinloginresponse">LinkedInLoginResponse</a>; } | { provider: 'tiktok'; result: <a href="#tiktokloginresponse">TikTokLoginResponse</a>; } | { provider: 'anyoauth'; result: <a href="#anyoauthloginresponse">AnyOAuthLoginResponse</a>; } | { provider: 'oauth2'; result: <a href="#oauth2loginresponse">OAuth2LoginResponse</a>; }</code>


#### ProviderSpecificCallResponseMap

<code>{ 'facebook#getProfile': <a href="#facebookgetprofileresponse">FacebookGetProfileResponse</a>; 'facebook#requestTracking': <a href="#facebookrequesttrackingresponse">FacebookRequestTrackingResponse</a>; 'google#createRestoreCredential': <a href="#googlecreaterestorecredentialresponse">GoogleCreateRestoreCredentialResponse</a>; 'google#getRestoreCredential': <a href="#googlegetrestorecredentialresponse">GoogleGetRestoreCredentialResponse</a>; 'google#clearRestoreCredential': <a href="#googleclearrestorecredentialresponse">GoogleClearRestoreCredentialResponse</a>; }</code>


#### ProviderSpecificCall

<code>'facebook#getProfile' | 'facebook#requestTracking' | 'google#createRestoreCredential' | 'google#getRestoreCredential' | 'google#clearRestoreCredential'</code>


#### ProviderSpecificCallOptionsMap

<code>{ 'facebook#getProfile': <a href="#facebookgetprofileoptions">FacebookGetProfileOptions</a>; 'facebook#requestTracking': <a href="#facebookrequesttrackingoptions">FacebookRequestTrackingOptions</a>; 'google#createRestoreCredential': <a href="#googlecreaterestorecredentialoptions">GoogleCreateRestoreCredentialOptions</a>; 'google#getRestoreCredential': <a href="#googlegetrestorecredentialoptions">GoogleGetRestoreCredentialOptions</a>; 'google#clearRestoreCredential': <a href="#googleclearrestorecredentialoptions">GoogleClearRestoreCredentialOptions</a>; }</code>


#### FacebookRequestTrackingOptions

<code><a href="#record">Record</a>&lt;string, never&gt;</code>


#### GoogleClearRestoreCredentialOptions

Options for `google#clearRestoreCredential` (no fields).

<code><a href="#record">Record</a>&lt;string, never&gt;</code>

</docgen-api>


## Privacy Manifest for App Developers

If you use Google, Facebook, or Apple login, you must declare the data collected by their SDKs in your app's `PrivacyInfo.xcprivacy` file (not in the plugin).

Add this file in your app at: `ios/App/PrivacyInfo.xcprivacy`

### Google Sign-In Example
```json
{
  "NSPrivacyCollectedDataTypes": [
    { "NSPrivacyCollectedDataType": "EmailAddress", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false },
    { "NSPrivacyCollectedDataType": "Name", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false },
    { "NSPrivacyCollectedDataType": "UserID", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false }
  ]
}
```

### Facebook Login Example
```json
{
  "NSPrivacyCollectedDataTypes": [
    { "NSPrivacyCollectedDataType": "EmailAddress", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false },
    { "NSPrivacyCollectedDataType": "Name", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false },
    { "NSPrivacyCollectedDataType": "UserID", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false },
    { "NSPrivacyCollectedDataType": "FriendsList", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false }
  ]
}
```

### Apple Sign-In Example
```json
{
  "NSPrivacyCollectedDataTypes": [
    { "NSPrivacyCollectedDataType": "EmailAddress", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false },
    { "NSPrivacyCollectedDataType": "Name", "NSPrivacyCollectedDataTypeLinked": true, "NSPrivacyCollectedDataTypeTracking": false }
  ]
}
```

- Adjust the data types to match your app's usage and the SDK documentation.
- See [Apple docs](https://developer.apple.com/documentation/bundleresources/privacy_manifest_files/) for all allowed keys and values.

## Combine facebook and google URL handler

Use **AppDelegate** handlers only when your app does **not** use the Capacitor 8.5 UIScene manifest. With UIScene, forward all contexts from `SceneDelegate.scene(_:openURLContexts:)` to `SceneDelegateProxy.shared.scene(scene, openURLContexts:)` and let the plugin observer call the SDK handlers (see [Google iOS setup](./docs/setup_google.md#url-opens-with-capacitor-85-uiscene) and the Facebook iOS section above).

This plugin listens for Capacitor's `capacitorOpenURL` notification and calls the Facebook and Google URL handlers for you when those SDKs are linked. It also listens for `capacitorOpenUniversalLink` and routes matching Facebook App Links into the Facebook SDK (Google still uses the open URL path). Custom native URL code is optional.

### AppDelegate.swift (pre-8.5 / no scene manifest)

```swift
    func application(_ app: UIApplication, open url: URL, options: [UIApplication.OpenURLOptionsKey: Any] = [:]) -> Bool {
        // Forward every URL so Capacitor posts capacitorOpenURL. This plugin's observer calls the Facebook and Google handlers.
        return ApplicationDelegateProxy.shared.application(app, open: url, options: options)
    }
```

### SceneDelegate.swift (Capacitor 8.5+)

```swift
    func scene(_ scene: UIScene, openURLContexts URLContexts: Set<UIOpenURLContext>) {
        // Forward every context. The plugin observer calls the Facebook and Google
        // URL handlers once per URL, so do not call them here as well.
        SceneDelegateProxy.shared.scene(scene, openURLContexts: URLContexts)
    }
```

### Credits

This plugin implementation of google is based on [CapacitorGoogleAuth](https://github.com/CodetrixStudio/CapacitorGoogleAuth) with a lot of rework, the current maintainer is unreachable, we are thankful for his work and are now going forward on our own!
Thanks to [reslear](https://github.com/reslear) for helping to transfer users to this plugin from the old one and all the work.
