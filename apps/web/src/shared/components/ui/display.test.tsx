import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { expect, it } from 'vitest';
import { Alert } from './Alert';
import { DsIcon } from './DsIcon';
import { SidebarItem } from './SidebarItem';
import { StatusChip } from './StatusChip';

it('Alert uses role=status for info and success', () => {
  const { rerender } = render(<Alert tone="info" title="Saved draft" />);
  expect(screen.getByRole('status')).toHaveTextContent('Saved draft');
  expect(screen.getByRole('status')).toHaveClass('ds-alert--info');

  rerender(<Alert tone="success" title="Done" />);
  expect(screen.getByRole('status')).toHaveClass('ds-alert--success');
});

it('Alert uses role=alert for warning and danger, with title and body', () => {
  const { rerender } = render(
    <Alert tone="danger" title="Payment failed">
      Try again later.
    </Alert>,
  );
  const alert = screen.getByRole('alert');
  expect(alert).toHaveClass('ds-alert--danger');
  expect(alert).toHaveTextContent('Payment failed');
  expect(alert).toHaveTextContent('Try again later.');

  rerender(<Alert tone="warning" title="Check details" />);
  expect(screen.getByRole('alert')).toHaveClass('ds-alert--warning');
});

it('StatusChip shows the label with a tone class and a decorative dot', () => {
  const { container } = render(<StatusChip tone="accent" label="Prized" />);

  const chip = screen.getByText('Prized');
  expect(chip).toHaveClass('ds-chip', 'ds-chip--accent');
  expect(container.querySelector('.ds-chip__dot')).toHaveAttribute('aria-hidden', 'true');
});

it('DsIcon is decorative and sized', () => {
  const { container } = render(<DsIcon name="home" size={16} />);

  const svg = container.querySelector('svg');
  expect(svg).toHaveAttribute('aria-hidden', 'true');
  expect(svg).toHaveAttribute('width', '16');
});

function renderNav(path: string) {
  return render(
    <MemoryRouter initialEntries={[path]}>
      <SidebarItem to="/" end label="Dashboard" icon={<DsIcon name="home" />} />
      <SidebarItem to="/customers" label="Customers" icon={<DsIcon name="home" />} />
    </MemoryRouter>,
  );
}

it('SidebarItem marks only the current route as active', () => {
  renderNav('/customers/42');

  const customers = screen.getByRole('link', { name: 'Customers' });
  const dashboard = screen.getByRole('link', { name: 'Dashboard' });
  expect(customers).toHaveClass('ds-sidebar-item--active');
  expect(customers).toHaveAttribute('aria-current', 'page');
  expect(dashboard).not.toHaveClass('ds-sidebar-item--active');
  expect(dashboard).toHaveAttribute('href', '/');
});
