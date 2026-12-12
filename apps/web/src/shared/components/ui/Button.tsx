import type { ButtonHTMLAttributes } from 'react';
import './Button.css';

type ButtonProps = ButtonHTMLAttributes<HTMLButtonElement> & {
  /** Figma "Button" 3:51. One filled Primary per view. */
  variant?: 'primary' | 'secondary' | 'ghost' | 'danger';
  /** M = 44px high, S = 36px high. */
  size?: 'm' | 's';
};

export function Button({
  variant = 'primary',
  size = 'm',
  type = 'button',
  className,
  ...rest
}: ButtonProps) {
  const classes = ['ds-button', `ds-button--${variant}`, `ds-button--${size}`];
  if (className) classes.push(className);
  return <button type={type} className={classes.join(' ')} {...rest} />;
}
