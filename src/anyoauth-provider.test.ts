import { describe, expect, test } from 'bun:test';

import {
  ANYOAUTH_PROVIDER_ID,
  asAnyOAuthLoginResult,
  buildAnyOAuthLoginOptions,
  buildAnyOAuthOAuthConfig,
  isAnyOAuthOAuthResult,
  normalizeAnyOAuthProvider,
} from './anyoauth-provider';
import type { OAuth2LoginResponse } from './definitions';

const loginResponse: OAuth2LoginResponse = {
  providerId: ANYOAUTH_PROVIDER_ID,
  accessToken: { token: 'aop_token', tokenType: 'bearer' },
  idToken: null,
  refreshToken: null,
  resourceData: { subject: 'sub_123' },
  scope: ['profile'],
  tokenType: 'bearer',
  expiresIn: 900,
};

describe('buildAnyOAuthOAuthConfig', () => {
  test('maps AnyOAuth defaults onto the generic OAuth2 provider', () => {
    const config = buildAnyOAuthOAuthConfig({
      clientId: 'client-id',
      redirectUrl: 'https://app.example.com/auth/anyoauth',
    });

    expect(config.appId).toBe('client-id');
    expect(config.authorizationBaseUrl).toBe('https://api.anyoauth.com/authorize');
    expect(config.accessTokenEndpoint).toBe('https://api.anyoauth.com/v1/token');
    expect(config.resourceUrl).toBe('https://api.anyoauth.com/v1/profile');
    expect(config.responseType).toBe('code');
    expect(config.pkceEnabled).toBe(true);
    expect(config.scope).toBe('profile');
    expect(config.additionalParameters).toEqual({ provider: 'google' });
  });

  test('supports upstream providers, invalid fallback, secrets and scopes', () => {
    expect(normalizeAnyOAuthProvider('github')).toBe('github');
    expect(normalizeAnyOAuthProvider('email')).toBe('email');
    expect(normalizeAnyOAuthProvider('invalid')).toBe('google');
    expect(normalizeAnyOAuthProvider(undefined)).toBe('google');

    const config = buildAnyOAuthOAuthConfig({
      clientId: 'client-id',
      clientSecret: 'client-secret',
      redirectUrl: 'myapp://auth/anyoauth',
      provider: 'github',
      scopes: ['profile', 'email'],
    });

    expect(config.clientSecret).toBe('client-secret');
    expect(config.scope).toBe('profile email');
    expect(config.additionalParameters).toEqual({ provider: 'github' });
  });

  test('allows explicit endpoint, scope and additional parameter overrides', () => {
    const config = buildAnyOAuthOAuthConfig({
      clientId: 'client-id',
      redirectUrl: 'https://app.example.com/auth/anyoauth',
      provider: 'email',
      scope: ['profile', 'openid'],
      authorizationBaseUrl: 'https://proxy.example.com/authorize',
      accessTokenEndpoint: 'https://proxy.example.com/token',
      resourceUrl: 'https://proxy.example.com/profile',
      pkceEnabled: false,
      additionalParameters: { prompt: 'consent', provider: 'github' },
    });

    expect(config.authorizationBaseUrl).toBe('https://proxy.example.com/authorize');
    expect(config.accessTokenEndpoint).toBe('https://proxy.example.com/token');
    expect(config.resourceUrl).toBe('https://proxy.example.com/profile');
    expect(config.pkceEnabled).toBe(false);
    expect(config.scope).toBe('profile openid');
    expect(config.additionalParameters).toEqual({ provider: 'github', prompt: 'consent' });
  });
});

describe('AnyOAuth login options and result helpers', () => {
  test('builds OAuth2 login options for the anyoauth provider', () => {
    expect(buildAnyOAuthLoginOptions()).toEqual({ providerId: ANYOAUTH_PROVIDER_ID });
    expect(buildAnyOAuthLoginOptions({ scope: 'profile' })).toEqual({
      providerId: ANYOAUTH_PROVIDER_ID,
      scope: 'profile',
    });
  });

  test('generates state for redirect flows and preserves explicit state', () => {
    const redirect = buildAnyOAuthLoginOptions({ flow: 'redirect' });
    expect(redirect.providerId).toBe(ANYOAUTH_PROVIDER_ID);
    expect(redirect.state).toHaveLength(32);
    expect(buildAnyOAuthLoginOptions({ flow: 'redirect', state: 'explicit' }).state).toBe('explicit');
    expect(buildAnyOAuthLoginOptions({ flow: 'popup' }).state).toBeUndefined();
  });

  test('detects and remaps oauth2 results for anyoauth', () => {
    const oauthResult = { provider: 'oauth2' as const, result: loginResponse };
    expect(isAnyOAuthOAuthResult(oauthResult)).toBe(true);
    expect(asAnyOAuthLoginResult(oauthResult)).toEqual({ provider: 'anyoauth', result: loginResponse });

    expect(
      isAnyOAuthOAuthResult({
        provider: 'oauth2',
        result: { ...loginResponse, providerId: 'other' },
      }),
    ).toBe(false);
  });
});
