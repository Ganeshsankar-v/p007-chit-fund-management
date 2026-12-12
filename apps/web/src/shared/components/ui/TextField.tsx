import { useId, type InputHTMLAttributes } from 'react';
import { FieldMessage } from './FieldMessage';
import './Field.css';

type TextFieldProps = Omit<InputHTMLAttributes<HTMLInputElement>, 'id'> & {
  /** Figma "Input" 3:79. */
  label: string;
  helper?: string;
  /** When set, the field is invalid and this message is announced. */
  error?: string;
};

export function TextField({ label, helper, error, ...rest }: TextFieldProps) {
  const id = useId();
  const messageId = `${id}-message`;
  const hasMessage = Boolean(error || helper);
  return (
    <div className="ds-field">
      <label className="ds-field__label" htmlFor={id}>
        {label}
      </label>
      <input
        id={id}
        className="ds-field__input"
        aria-invalid={error ? true : undefined}
        aria-describedby={hasMessage ? messageId : undefined}
        {...rest}
      />
      <FieldMessage id={messageId} error={error} helper={helper} />
    </div>
  );
}
