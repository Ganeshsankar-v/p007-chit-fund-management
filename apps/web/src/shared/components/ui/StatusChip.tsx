import './StatusChip.css';

export type StatusTone =
  | 'success'
  | 'warning'
  | 'danger'
  | 'info'
  | 'neutral'
  | 'accent'
  | 'brand';

type StatusChipProps = {
  /** Figma "Status chip" 3:119. The feature maps its status to a tone. */
  tone: StatusTone;
  label: string;
};

/** Dot plus label, so the status is never conveyed by colour alone. */
export function StatusChip({ tone, label }: StatusChipProps) {
  return (
    <span className={`ds-chip ds-chip--${tone}`}>
      <span className="ds-chip__dot" aria-hidden="true" />
      {label}
    </span>
  );
}
