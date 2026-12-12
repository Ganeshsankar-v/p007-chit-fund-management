import type { ReactNode } from 'react';
import { DsIcon } from './DsIcon';
import './MobileAppBar.css';

type BackProps =
  | { onBack: () => void; backLabel: string }
  | { onBack?: undefined; backLabel?: undefined };

type MobileAppBarProps = BackProps & {
  /** Figma "Mobile app bar" 4:117 (Back=true 4:102, Back=false 4:111). */
  title: string;
  /** Trailing 44×44 action slot, for example an icon button supplied by the screen. */
  action?: ReactNode;
};

export function MobileAppBar({ title, onBack, backLabel, action }: MobileAppBarProps) {
  return (
    <header className="ds-app-bar">
      {onBack && (
        <button type="button" className="ds-app-bar__back" aria-label={backLabel} onClick={onBack}>
          <DsIcon name="chevron-left" />
        </button>
      )}
      <h1 className="ds-app-bar__title">{title}</h1>
      {action && <div className="ds-app-bar__action">{action}</div>}
    </header>
  );
}
