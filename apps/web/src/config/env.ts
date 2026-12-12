/** Typed access to Vite environment variables. */
export const API_URL: string =
  import.meta.env.VITE_API_URL ?? 'http://localhost:3000';

/** Interface languages (REQ-NFR-015). */
export const LANGUAGES = ['en', 'ta'] as const;
export type Language = (typeof LANGUAGES)[number];

/** Initial language (LLD §11.2); anything other than `ta` means English. */
export const DEFAULT_LANGUAGE: Language =
  import.meta.env.VITE_DEFAULT_LANGUAGE === 'ta' ? 'ta' : 'en';
