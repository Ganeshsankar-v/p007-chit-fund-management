import type { ReactNode } from 'react';
import './TableCell.css';

export type TableCellType = 'header' | 'body' | 'body-strong' | 'numeric';

type TableCellProps = {
  /** Figma "Table cell" 4:95 (Header 4:87, Body 4:89, Body Strong 4:91, Numeric 4:93). */
  type: TableCellType;
  children: ReactNode;
};

/** Header renders a column header (<th scope="col">); the other types render a <td>. */
export function TableCell({ type, children }: TableCellProps) {
  const className = `ds-table-cell ds-table-cell--${type}`;
  if (type === 'header') {
    return (
      <th scope="col" className={className}>
        {children}
      </th>
    );
  }
  return <td className={className}>{children}</td>;
}
