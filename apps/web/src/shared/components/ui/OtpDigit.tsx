import type { InputHTMLAttributes } from 'react';
import './OtpDigit.css';

type OtpDigitProps = Omit<
  InputHTMLAttributes<HTMLInputElement>,
  'type' | 'value' | 'onChange' | 'maxLength'
> & {
  /** Figma "OTP digit" 3:165. One box of an OTP entry row. */
  value: string;
  onChange: (digit: string) => void;
  /** Accessible name, e.g. "Digit 1 of 6" (copy comes from the screen design). */
  'aria-label': string;
  invalid?: boolean;
};

/** Keeps only the last digit typed, so typing over a filled box replaces it. */
export function OtpDigit({ value, onChange, invalid, ...rest }: OtpDigitProps) {
  return (
    <input
      type="text"
      inputMode="numeric"
      autoComplete="one-time-code"
      maxLength={2}
      className="ds-otp"
      value={value}
      aria-invalid={invalid ? true : undefined}
      onChange={(event) => {
        const digits = event.target.value.replace(/\D/g, '');
        onChange(digits.slice(-1));
      }}
      {...rest}
    />
  );
}
