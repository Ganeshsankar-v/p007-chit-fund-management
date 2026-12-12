import type { ReactNode } from 'react';
import { Link } from 'react-router-dom';
import { DsIcon } from './DsIcon';
import './ListRow.css';

type ListRowProps = {
  /** Figma "List row" 4:74. The whole row links to the item (trailing chevron). */
  to: string;
  icon: ReactNode;
  title: string;
  support: string;
  amount: string;
  meta: string;
};

export function ListRow({ to, icon, title, support, amount, meta }: ListRowProps) {
  return (
    <Link to={to} className="ds-list-row">
      <span className="ds-list-row__tile" aria-hidden="true">
        {icon}
      </span>
      <span className="ds-list-row__text">
        <span className="ds-list-row__title">{title}</span>
        <span className="ds-list-row__support">{support}</span>
      </span>
      <span className="ds-list-row__trailing">
        <span className="ds-list-row__amount">{amount}</span>
        <span className="ds-list-row__meta">{meta}</span>
      </span>
      <DsIcon name="chevron-right" className="ds-list-row__chevron" />
    </Link>
  );
}
