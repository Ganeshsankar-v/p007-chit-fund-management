import { useId, type SelectHTMLAttributes } from 'react';
import { DsIcon } from './DsIcon';
import { FieldMessage } from './FieldMessage';
import './Field.css';

export type SelectOption = { value: string; label: string };

type SelectFieldProps = Omit<SelectHTMLAttributes<HTMLSelectElement>, 'id' | 'children'> & {
  /** Figma "Select" 3:97. */
  label: string;
  options: ReadonlyArray<SelectOption>;
  /** Shown as an empty, unselectable first option (copy comes from the screen design). */
  placeholder?: string;
  helper?: string;
  error?: string;
};

export function SelectField({
  label,
  options,
  placeholder,
  helper,
  error,
  ...rest
}: SelectFieldProps) {
  const id = useId();
  const messageId = `${id}-message`;
  const hasMessage = Boolean(error || helper);
  return (
    <div className="ds-field">
      <label className="ds-field__label" htmlFor={id}>
        {label}
      </label>
      <div className="ds-field__control">
        <select
          id={id}
          className="ds-field__input ds-field__input--select"
          aria-invalid={error ? true : undefined}
          aria-describedby={hasMessage ? messageId : undefined}
          {...rest}
        >
          {placeholder !== undefined ? (
            <option value="" disabled>
              {placeholder}
            </option>
          ) : null}
          {options.map((option) => (
            <option key={option.value} value={option.value}>
              {option.label}
            </option>
          ))}
        </select>
        <DsIcon name="chevron-down" className="ds-field__chevron" />
      </div>
      <FieldMessage id={messageId} error={error} helper={helper} />
    </div>
  );
}
