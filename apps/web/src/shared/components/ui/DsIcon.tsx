export type DsIconName =
  | 'info'
  | 'check'
  | 'alert-triangle'
  | 'chevron-down'
  | 'chevron-left'
  | 'chevron-right'
  | 'home';

/** 20×20 stroke paths from the Figma library icons (page 2:102), drawn with currentColor. */
const PATHS: Record<DsIconName, React.ReactNode> = {
  info: (
    <>
      <path d="M17.5 10C17.5 14.1421 14.1421 17.5 10 17.5C5.85786 17.5 2.5 14.1421 2.5 10C2.5 5.85786 5.85786 2.5 10 2.5C14.1421 2.5 17.5 5.85786 17.5 10Z" />
      <path d="M10 9.16667V13.3333M10 6.66667H10.0083" />
    </>
  ),
  check: <path d="M4.16667 10L8.33333 14.1667L15.8333 5.83333" />,
  'alert-triangle': (
    <>
      <path d="M8.58333 3.33333L2.08333 15C1.93813 15.2514 1.86112 15.5364 1.85993 15.8267C1.85874 16.117 1.93341 16.4026 2.07655 16.6552C2.21969 16.9078 2.42632 17.1186 2.67599 17.2668C2.92566 17.415 3.20971 17.4954 3.5 17.5H16.5C16.7903 17.4954 17.0743 17.415 17.324 17.2668C17.5737 17.1186 17.7803 16.9078 17.9235 16.6552C18.0666 16.4026 18.1413 16.117 18.1401 15.8267C18.1389 15.5364 18.0619 15.2514 17.9167 15L11.4167 3.33333C11.2672 3.09215 11.0586 2.89312 10.8107 2.7551C10.5628 2.61708 10.2837 2.54464 10 2.54464C9.71625 2.54464 9.43721 2.61708 9.18929 2.7551C8.94138 2.89312 8.73281 3.09215 8.58333 3.33333Z" />
      <path d="M10 7.5V10.8333M10 14.1667H10.0083" />
    </>
  ),
  'chevron-down': <path d="M5 7.5L10 12.5L15 7.5" />,
  'chevron-left': <path d="M12.5 5L7.5 10L12.5 15" />,
  'chevron-right': <path d="M7.5 5L12.5 10L7.5 15" />,
  home: (
    <>
      <path d="M2.5 8.75L10 2.5L17.5 8.75" />
      <path d="M4.16667 7.91667V17.5H15.8333V7.91667" />
      <path d="M8.33333 17.5V12.5H11.6667V17.5" />
    </>
  ),
};

type DsIconProps = {
  name: DsIconName;
  /** Rendered size in px; the Figma library uses 20 and 16. */
  size?: 16 | 20;
  className?: string;
};

/** Design-system stroke icon; decorative (meaning always comes from adjacent text). */
export function DsIcon({ name, size = 20, className }: DsIconProps) {
  return (
    <svg
      className={className}
      width={size}
      height={size}
      viewBox="0 0 20 20"
      fill="none"
      stroke="currentColor"
      strokeWidth="1.66667"
      strokeLinecap="round"
      strokeLinejoin="round"
      aria-hidden="true"
      focusable="false"
    >
      {PATHS[name]}
    </svg>
  );
}
