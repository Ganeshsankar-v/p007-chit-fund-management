/**
 * English bundle (REQ-NFR-015). Keys are added with the screens that use them;
 * `ta.ts` must carry the same keys (enforced by its type).
 */
export const en = {
  'language.en': 'EN',
  'language.ta': 'தமிழ்',
} as const;

export type MessageKey = keyof typeof en;
