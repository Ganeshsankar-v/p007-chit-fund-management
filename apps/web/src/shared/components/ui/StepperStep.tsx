import { DsIcon } from './DsIcon';
import './StepperStep.css';

export type StepState = 'done' | 'current' | 'upcoming';

type StepperStepProps = {
  /** Figma "Stepper step" 4:65 (Done 4:52, Current 4:57, Upcoming 4:61). Place inside an <ol>. */
  state: StepState;
  /** Shown in the dot for Current and Upcoming; Done shows a check instead. */
  number: number;
  label: string;
  /** Screen-reader text for the step's state, supplied by the screen. */
  stateLabel?: string;
};

export function StepperStep({ state, number, label, stateLabel }: StepperStepProps) {
  return (
    <li
      className={`ds-step ds-step--${state}`}
      aria-current={state === 'current' ? 'step' : undefined}
    >
      <span className="ds-step__dot" aria-hidden="true">
        {state === 'done' ? <DsIcon name="check" size={16} /> : number}
      </span>
      <span className="ds-step__label">{label}</span>
      {stateLabel && <span className="sr-only">{stateLabel}</span>}
    </li>
  );
}
