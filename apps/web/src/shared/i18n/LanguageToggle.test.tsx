import { fireEvent, render, renderHook, screen } from '@testing-library/react';
import { afterEach, expect, it } from 'vitest';
import { useI18n } from './i18nContext';
import { LanguageProvider } from './LanguageProvider';
import { LanguageToggle } from './LanguageToggle';

afterEach(() => {
  document.documentElement.lang = '';
});

// TC-215 step 2 (unit level): choosing "தமிழ்" switches the interface to Tamil.
it('switches the interface language to Tamil and back to English', () => {
  render(
    <LanguageProvider initialLanguage="en">
      <LanguageToggle />
    </LanguageProvider>,
  );

  const english = screen.getByRole('button', { name: 'EN' });
  const tamil = screen.getByRole('button', { name: 'தமிழ்' });
  expect(english).toHaveAttribute('aria-pressed', 'true');
  expect(tamil).toHaveAttribute('aria-pressed', 'false');
  expect(document.documentElement.lang).toBe('en');

  fireEvent.click(tamil);
  expect(tamil).toHaveAttribute('aria-pressed', 'true');
  expect(english).toHaveAttribute('aria-pressed', 'false');
  expect(document.documentElement.lang).toBe('ta');

  fireEvent.click(english);
  expect(english).toHaveAttribute('aria-pressed', 'true');
  expect(document.documentElement.lang).toBe('en');
});

it('marks each option with its own language for the Tamil font', () => {
  render(
    <LanguageProvider>
      <LanguageToggle />
    </LanguageProvider>,
  );

  expect(screen.getByRole('button', { name: 'தமிழ்' })).toHaveAttribute('lang', 'ta');
  expect(screen.getByRole('button', { name: 'EN' })).toHaveAttribute('lang', 'en');
});

it('opens in the initial language it is given', () => {
  render(
    <LanguageProvider initialLanguage="ta">
      <LanguageToggle />
    </LanguageProvider>,
  );

  expect(screen.getByRole('button', { name: 'தமிழ்' })).toHaveAttribute(
    'aria-pressed',
    'true',
  );
  expect(document.documentElement.lang).toBe('ta');
});

it('defaults to English when VITE_DEFAULT_LANGUAGE is not set', () => {
  const { result } = renderHook(() => useI18n(), { wrapper: LanguageProvider });

  expect(result.current.language).toBe('en');
  expect(result.current.t('language.ta')).toBe('தமிழ்');
});

it('throws when used outside the provider', () => {
  expect(() => renderHook(() => useI18n())).toThrow(
    'useI18n must be used inside LanguageProvider',
  );
});
