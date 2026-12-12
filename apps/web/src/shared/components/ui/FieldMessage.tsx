import { DsIcon } from './DsIcon';
import './Field.css';

type FieldMessageProps = {
  id: string;
  error?: string;
  helper?: string;
};

/** Helper text, or an error with an icon so it is never shown by colour alone. */
export function FieldMessage({ id, error, helper }: FieldMessageProps) {
  if (error) {
    return (
      <p id={id} className="ds-field__message ds-field__message--error">
        <DsIcon name="alert-triangle" size={16} />
        {error}
      </p>
    );
  }
  if (helper) {
    return (
      <p id={id} className="ds-field__message">
        {helper}
      </p>
    );
  }
  return null;
}
