import { fireEvent, render, screen } from '@testing-library/react';
import { useState } from 'react';
import { expect, it, vi } from 'vitest';
import { Button } from './Button';
import { Checkbox } from './Checkbox';
import { OtpDigit } from './OtpDigit';
import { SelectField } from './SelectField';
import { TextField } from './TextField';

it('Button defaults to a primary, medium, non-submitting button', () => {
  const onClick = vi.fn();
  render(<Button onClick={onClick}>Save</Button>);

  const button = screen.getByRole('button', { name: 'Save' });
  expect(button).toHaveAttribute('type', 'button');
  expect(button).toHaveClass('ds-button--primary', 'ds-button--m');
  fireEvent.click(button);
  expect(onClick).toHaveBeenCalledOnce();
});

it('Button applies variant, size and extra classes, and blocks clicks when disabled', () => {
  const onClick = vi.fn();
  render(
    <Button variant="danger" size="s" className="extra" disabled onClick={onClick}>
      Delete
    </Button>,
  );

  const button = screen.getByRole('button', { name: 'Delete' });
  expect(button).toHaveClass('ds-button--danger', 'ds-button--s', 'extra');
  expect(button).toBeDisabled();
  fireEvent.click(button);
  expect(onClick).not.toHaveBeenCalled();
});

it('TextField labels its input and describes it with the helper text', () => {
  render(<TextField label="Mobile number" helper="10 digits" />);

  const input = screen.getByLabelText('Mobile number');
  expect(input).not.toHaveAttribute('aria-invalid');
  expect(input).toHaveAccessibleDescription('10 digits');
});

it('TextField announces an error in text, not colour alone', () => {
  render(<TextField label="Mobile number" helper="10 digits" error="Enter a mobile number" />);

  const input = screen.getByLabelText('Mobile number');
  expect(input).toHaveAttribute('aria-invalid', 'true');
  expect(input).toHaveAccessibleDescription('Enter a mobile number');
  expect(screen.queryByText('10 digits')).not.toBeInTheDocument();
});

it('TextField without helper or error has no description', () => {
  render(<TextField label="Name" disabled />);

  const input = screen.getByLabelText('Name');
  expect(input).not.toHaveAttribute('aria-describedby');
  expect(input).toBeDisabled();
});

const OPTIONS = [
  { value: 'a', label: 'Option A' },
  { value: 'b', label: 'Option B' },
];

it('SelectField shows an unselectable placeholder and reports the chosen value', () => {
  const onChange = vi.fn();
  render(
    <SelectField
      label="Branch"
      options={OPTIONS}
      placeholder="Select an option"
      defaultValue=""
      onChange={onChange}
    />,
  );

  const select = screen.getByLabelText('Branch');
  expect(select).toHaveValue('');
  expect(screen.getByRole('option', { name: 'Select an option' })).toBeDisabled();

  fireEvent.change(select, { target: { value: 'b' } });
  expect(onChange).toHaveBeenCalledOnce();
  expect(select).toHaveValue('b');
});

it('SelectField without a placeholder lists only the options and can show an error', () => {
  render(<SelectField label="Branch" options={OPTIONS} error="Choose a branch" />);

  const select = screen.getByLabelText('Branch');
  expect(screen.getAllByRole('option')).toHaveLength(2);
  expect(select).toHaveAttribute('aria-invalid', 'true');
  expect(select).toHaveAccessibleDescription('Choose a branch');
});

it('SelectField helper text describes the select', () => {
  render(<SelectField label="Branch" options={OPTIONS} helper="Where the group runs" />);

  expect(screen.getByLabelText('Branch')).toHaveAccessibleDescription('Where the group runs');
});

it('Checkbox toggles through its label', () => {
  render(<Checkbox label="I agree" />);

  const checkbox = screen.getByRole('checkbox', { name: 'I agree' });
  expect(checkbox).not.toBeChecked();
  fireEvent.click(screen.getByText('I agree'));
  expect(checkbox).toBeChecked();
});

it('Checkbox passes through disabled state and extra classes', () => {
  const { container } = render(<Checkbox label="Locked" className="extra" disabled />);

  expect(screen.getByRole('checkbox', { name: 'Locked' })).toBeDisabled();
  expect(container.firstChild).toHaveClass('ds-checkbox', 'extra');
});

function OtpHarness({ invalid }: { invalid?: boolean }) {
  const [digit, setDigit] = useState('');
  return (
    <OtpDigit aria-label="Digit 1 of 6" value={digit} onChange={setDigit} invalid={invalid} />
  );
}

it('OtpDigit keeps one digit, replaces it on retype and ignores non-digits', () => {
  render(<OtpHarness />);

  const input = screen.getByRole('textbox', { name: 'Digit 1 of 6' });
  expect(input).toHaveAttribute('inputmode', 'numeric');
  expect(input).not.toHaveAttribute('aria-invalid');

  fireEvent.change(input, { target: { value: '4' } });
  expect(input).toHaveValue('4');
  fireEvent.change(input, { target: { value: '47' } });
  expect(input).toHaveValue('7');
  fireEvent.change(input, { target: { value: 'x' } });
  expect(input).toHaveValue('');
});

it('OtpDigit marks the error state for assistive tech', () => {
  render(<OtpHarness invalid />);

  expect(screen.getByRole('textbox', { name: 'Digit 1 of 6' })).toHaveAttribute(
    'aria-invalid',
    'true',
  );
});
