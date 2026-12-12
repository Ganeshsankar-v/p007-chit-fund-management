import type { InputHTMLAttributes } from 'react';
import { DsIcon } from './DsIcon';
import './Checkbox.css';

type CheckboxProps = Omit<InputHTMLAttributes<HTMLInputElement>, 'type'> & {
  /** Figma "Checkbox" 3:156. */
  label: string;
};

/** Native checkbox (keyboard and screen-reader behaviour) behind the designed box. */
export function Checkbox({ label, className, ...rest }: CheckboxProps) {
  return (
    <label className={className ? `ds-checkbox ${className}` : 'ds-checkbox'}>
      <input type="checkbox" className="ds-checkbox__input" {...rest} />
      <span className="ds-checkbox__box" aria-hidden="true">
        <DsIcon name="check" size={16} className="ds-checkbox__check" />
      </span>
      {label}
    </label>
  );
}
