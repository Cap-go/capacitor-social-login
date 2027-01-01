import type {
  AnyOAuthLoginOptions,
  AnyOAuthLoginResponse,
  AnyOAuthProviderConfig,
  LoginResult,
  OAuth2LoginOptions,
  OAuth2LoginResponse,
  OAuth2ProviderConfig,
} from './definitions';

export const ANYOAUTH_PROVIDER_ID = 'anyoauth';
const ANYOAUTH_REDIRECT_PENDING_KEY = 'capgo_social_login_anyoauth_redirect';
const ANYOAUTH_AUTH_URL = 'https://api.anyoauth.com/authorize';
const ANYOAUTH_TOKEN_URL = 'https://api.anyoauth.com/v1/token';
const ANYOAUTH_PROFILE_URL = 'https://api.anyoauth.com/v1/profile';
const ANYOAUTH_DEFAULT_SCOPE = 'profile';

const normalizeScope = (scope?: string | string[]): string => {
  if (!scope) return ANYOAUTH_DEFAULT_SCOPE;
  if (Array.isArray(scope)) {
    return scope.filter(Boolean).join(' ');
  }
  return scope;
};

export const normalizeAnyOAuthProvider = (provider?: string): 'google' | 'github' | 'email' => {
  return provider === 'github' || provider === 'email' ? provider : 'google';
};

export const buildAnyOAuthOAuthConfig = (config: AnyOAuthProviderConfig): OAuth2ProviderConfig => {
  const scope = normalizeScope(config.scope ?? config.scopes);
  const provider = normalizeAnyOAuthProvider(config.provider);

  return {
    ...config,
    appId: config.appId ?? config.clientId,
    clientSecret: config.clientSecret,
    authorizationBaseUrl: config.authorizationBaseUrl ?? config.authorizationEndpoint ?? ANYOAUTH_AUTH_URL,
    accessTokenEndpoint: config.accessTokenEndpoint ?? config.tokenEndpoint ?? ANYOAUTH_TOKEN_URL,
    resourceUrl: config.resourceUrl ?? ANYOAUTH_PROFILE_URL,
    responseType: config.responseType ?? 'code',
    pkceEnabled: config.pkceEnabled ?? true,
    scope,
    additionalParameters: {
      provider,
      ...(config.additionalParameters ?? {}),
    },
  };
};

const createOAuthState = (): string =>
  [...crypto.getRandomValues(new Uint8Array(16))].map((b) => b.toString(16).padStart(2, '0')).join('');

export const buildAnyOAuthLoginOptions = (options: AnyOAuthLoginOptions = {}): OAuth2LoginOptions => {
  const scope = options.scope ?? options.scopes;
  const loginOptions: OAuth2LoginOptions = {
    ...options,
    providerId: ANYOAUTH_PROVIDER_ID,
    ...(scope === undefined ? {} : { scope }),
  };

  // Bind convenience-redirect remapping to this OAuth state, not a generic sentinel.
  if (loginOptions.flow === 'redirect' && !loginOptions.state) {
    loginOptions.state = createOAuthState();
  }

  return loginOptions;
};

export const isAnyOAuthOAuthResult = (
  result: LoginResult,
): result is { provider: 'oauth2'; result: OAuth2LoginResponse } =>
  result.provider === 'oauth2' && result.result.providerId === ANYOAUTH_PROVIDER_ID;

export const asAnyOAuthLoginResult = (result: {
  provider: 'oauth2';
  result: OAuth2LoginResponse;
}): { provider: 'anyoauth'; result: AnyOAuthLoginResponse } => ({
  provider: 'anyoauth',
  result: result.result,
});

export const markAnyOAuthRedirectPending = (state: string): void => {
  try {
    sessionStorage.setItem(ANYOAUTH_REDIRECT_PENDING_KEY, state);
  } catch {
    // sessionStorage may be unavailable
  }
};

export const consumeAnyOAuthRedirectPending = (state?: string | null): boolean => {
  try {
    const pending = sessionStorage.getItem(ANYOAUTH_REDIRECT_PENDING_KEY);
    sessionStorage.removeItem(ANYOAUTH_REDIRECT_PENDING_KEY);
    return Boolean(pending && state && pending === state);
  } catch {
    return false;
  }
};
