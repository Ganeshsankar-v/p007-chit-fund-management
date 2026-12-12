import { LANGUAGES } from '../../config/env';
import { useI18n } from './i18nContext';
import './LanguageToggle.css';

/** The top-bar "EN / தமிழ்" language toggle (TC-215). */
export function LanguageToggle() {
  const { language, setLanguage, t } = useI18n();

  return (
    <div className="language-toggle" role="group">
      {LANGUAGES.map((option) => (
        <button
          key={option}
          type="button"
          lang={option}
          className="language-toggle__option"
          aria-pressed={language === option}
          onClick={() => setLanguage(option)}
        >
          {t(`language.${option}`)}
        </button>
      ))}
    </div>
  );
}
