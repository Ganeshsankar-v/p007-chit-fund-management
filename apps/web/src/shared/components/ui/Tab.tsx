import type { ButtonHTMLAttributes } from 'react';
import './Tab.css';

type TabProps = Omit<ButtonHTMLAttributes<HTMLButtonElement>, 'role' | 'children'> & {
  /** Figma "Tab" 4:51 (Default 4:45, Active 4:48). Place inside an element with role="tablist". */
  label: string;
  active: boolean;
};

export function Tab({ label, active, type = 'button', className, ...rest }: TabProps) {
  const classes = ['ds-tab'];
  if (active) classes.push('ds-tab--active');
  if (className) classes.push(className);
  return (
    <button
      type={type}
      role="tab"
      aria-selected={active}
      tabIndex={active ? 0 : -1}
      className={classes.join(' ')}
      {...rest}
    >
      <span className="ds-tab__label">{label}</span>
      <span className="ds-tab__underline" aria-hidden="true" />
    </button>
  );
}
