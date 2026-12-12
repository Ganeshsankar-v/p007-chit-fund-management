import { useCallback, useEffect, useMemo, useState, type ReactNode } from 'react';
import { DEFAULT_LANGUAGE, type Language } from '../../config/env';
import { en, type MessageKey } from './locales/en';
import { ta } from './locales/ta';
import { I18nContext } from './i18nContext';

const BUNDLES: Record<Language, Record<MessageKey, string>> = { en, ta };

type LanguageProviderProps = {
  children: ReactNode;
  initialLanguage?: Language;
};

/**
 * Holds the interface language (EN / TA, REQ-NFR-015) and mirrors it to
 * `<html lang>`, which switches the Tamil text styles in tokens.css.
 */
export function LanguageProvider({
  children,
  initialLanguage = DEFAULT_LANGUAGE,
}: LanguageProviderProps) {
  const [language, setLanguage] = useState<Language>(initialLanguage);

  useEffect(() => {
    document.documentElement.lang = language;
  }, [language]);

  const t = useCallback(
    (key: MessageKey) => BUNDLES[language][key],
    [language],
  );

  const value = useMemo(
    () => ({ language, setLanguage, t }),
    [language, t],
  );

  return <I18nContext.Provider value={value}>{children}</I18nContext.Provider>;
}
