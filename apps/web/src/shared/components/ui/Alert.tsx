import type { ReactNode } from 'react';
import { DsIcon, type DsIconName } from './DsIcon';
import './Alert.css';

type AlertTone = 'info' | 'success' | 'warning' | 'danger';

const ICONS: Record<AlertTone, DsIconName> = {
  info: 'info',
  success: 'check',
  warning: 'alert-triangle',
  danger: 'alert-triangle',
};

type AlertProps = {
  /** Figma "Alert" 3:147. */
  tone: AlertTone;
  title: string;
  children?: ReactNode;
};

/** Warning and danger interrupt assistive tech (role=alert); info and success are polite. */
export function Alert({ tone, title, children }: AlertProps) {
  const urgent = tone === 'warning' || tone === 'danger';
  return (
    <div className={`ds-alert ds-alert--${tone}`} role={urgent ? 'alert' : 'status'}>
      <DsIcon name={ICONS[tone]} className="ds-alert__icon" />
      <div className="ds-alert__text">
        <p className="ds-alert__title">{title}</p>
        {children ? <div className="ds-alert__body">{children}</div> : null}
      </div>
    </div>
  );
}
