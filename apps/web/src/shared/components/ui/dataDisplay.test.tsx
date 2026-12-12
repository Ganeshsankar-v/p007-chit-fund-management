import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { expect, it } from 'vitest';
import { DsIcon } from './DsIcon';
import { ListRow } from './ListRow';
import { TableCell } from './TableCell';

it('ListRow links the whole row and keeps the icons decorative', () => {
  const { container } = render(
    <MemoryRouter>
      <ListRow
        to="/chits/7"
        icon={<DsIcon name="home" />}
        title="Group A"
        support="Month 3 of 20"
        amount="₹ 5,000"
        meta="Due"
      />
    </MemoryRouter>,
  );

  const row = screen.getByRole('link');
  expect(row).toHaveClass('ds-list-row');
  expect(row).toHaveAttribute('href', '/chits/7');
  expect(row).toHaveTextContent('Group A');
  expect(row).toHaveTextContent('Month 3 of 20');
  expect(row).toHaveTextContent('₹ 5,000');
  expect(row).toHaveTextContent('Due');
  expect(container.querySelector('.ds-list-row__tile')).toHaveAttribute('aria-hidden', 'true');
  expect(container.querySelector('.ds-list-row__chevron')).toHaveAttribute('aria-hidden', 'true');
});

it('TableCell renders a column header and body cells by type', () => {
  render(
    <table>
      <thead>
        <tr>
          <TableCell type="header">Member</TableCell>
        </tr>
      </thead>
      <tbody>
        <tr>
          <TableCell type="body">Group A</TableCell>
          <TableCell type="body-strong">Ravi</TableCell>
          <TableCell type="numeric">₹ 5,000</TableCell>
        </tr>
      </tbody>
    </table>,
  );

  const header = screen.getByRole('columnheader', { name: 'Member' });
  expect(header).toHaveAttribute('scope', 'col');
  expect(header).toHaveClass('ds-table-cell', 'ds-table-cell--header');
  expect(screen.getByRole('cell', { name: 'Group A' })).toHaveClass('ds-table-cell--body');
  expect(screen.getByRole('cell', { name: 'Ravi' })).toHaveClass('ds-table-cell--body-strong');
  expect(screen.getByRole('cell', { name: '₹ 5,000' })).toHaveClass('ds-table-cell--numeric');
});

it('DsIcon provides the chevron icons used by ListRow and MobileAppBar', () => {
  const { container } = render(
    <>
      <DsIcon name="chevron-left" />
      <DsIcon name="chevron-right" />
    </>,
  );

  expect(container.querySelectorAll('svg path')).toHaveLength(2);
});
