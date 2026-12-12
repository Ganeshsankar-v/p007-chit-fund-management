import { fireEvent, render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { expect, it, vi } from 'vitest';
import { BottomNavItem } from './BottomNavItem';
import { DsIcon } from './DsIcon';
import { MobileAppBar } from './MobileAppBar';
import { StepperStep } from './StepperStep';
import { Tab } from './Tab';

function renderBottomNav(path: string) {
  return render(
    <MemoryRouter initialEntries={[path]}>
      <BottomNavItem to="/" end label="Home" icon={<DsIcon name="home" />} />
      <BottomNavItem to="/chits" label="Chits" icon={<DsIcon name="home" />} />
    </MemoryRouter>,
  );
}

it('BottomNavItem marks only the current route as active, icon decorative', () => {
  const { container } = renderBottomNav('/chits/7');

  const chits = screen.getByRole('link', { name: 'Chits' });
  const home = screen.getByRole('link', { name: 'Home' });
  expect(chits).toHaveClass('ds-bottom-nav-item', 'ds-bottom-nav-item--active');
  expect(chits).toHaveAttribute('aria-current', 'page');
  expect(home).not.toHaveClass('ds-bottom-nav-item--active');
  expect(home).not.toHaveAttribute('aria-current');
  expect(home).toHaveAttribute('href', '/');
  expect(container.querySelector('.ds-bottom-nav-item__pill')).toHaveAttribute(
    'aria-hidden',
    'true',
  );
});

it('Tab exposes role=tab with selection state and roving tabindex', () => {
  const onSelect = vi.fn();
  render(
    <div role="tablist" aria-label="Sections">
      <Tab label="Members" active onClick={onSelect} />
      <Tab label="Auctions" active={false} className="extra" onClick={onSelect} />
    </div>,
  );

  const members = screen.getByRole('tab', { name: 'Members' });
  const auctions = screen.getByRole('tab', { name: 'Auctions' });
  expect(members).toHaveAttribute('aria-selected', 'true');
  expect(members).toHaveAttribute('tabindex', '0');
  expect(members).toHaveClass('ds-tab', 'ds-tab--active');
  expect(members).toHaveAttribute('type', 'button');
  expect(auctions).toHaveAttribute('aria-selected', 'false');
  expect(auctions).toHaveAttribute('tabindex', '-1');
  expect(auctions).toHaveClass('ds-tab', 'extra');
  expect(auctions).not.toHaveClass('ds-tab--active');

  fireEvent.click(auctions);
  expect(onSelect).toHaveBeenCalledTimes(1);
});

it('StepperStep shows a check when done, the number otherwise, and marks the current step', () => {
  render(
    <ol>
      <StepperStep state="done" number={1} label="Details" stateLabel="Completed" />
      <StepperStep state="current" number={2} label="Members" />
      <StepperStep state="upcoming" number={3} label="Review" />
    </ol>,
  );

  const [done, current, upcoming] = screen.getAllByRole('listitem');
  expect(done).toHaveClass('ds-step', 'ds-step--done');
  expect(done.querySelector('.ds-step__dot svg')).not.toBeNull();
  expect(done).toHaveTextContent('DetailsCompleted');
  expect(done).not.toHaveAttribute('aria-current');

  expect(current).toHaveClass('ds-step--current');
  expect(current).toHaveAttribute('aria-current', 'step');
  expect(current.querySelector('.ds-step__dot')).toHaveTextContent('2');
  expect(current.querySelector('.ds-step__dot')).toHaveAttribute('aria-hidden', 'true');

  expect(upcoming).toHaveClass('ds-step--upcoming');
  expect(upcoming.querySelector('.ds-step__dot')).toHaveTextContent('3');
  expect(upcoming.querySelector('.sr-only')).toBeNull();
});

it('MobileAppBar with back renders a labelled back button and the action slot', () => {
  const onBack = vi.fn();
  render(
    <MobileAppBar
      title="Chit details"
      onBack={onBack}
      backLabel="Back"
      action={<button type="button">Notifications</button>}
    />,
  );

  expect(screen.getByRole('heading', { level: 1, name: 'Chit details' })).toBeInTheDocument();
  fireEvent.click(screen.getByRole('button', { name: 'Back' }));
  expect(onBack).toHaveBeenCalledTimes(1);
  expect(screen.getByRole('button', { name: 'Notifications' }).parentElement).toHaveClass(
    'ds-app-bar__action',
  );
});

it('MobileAppBar without back shows only the title', () => {
  const { container } = render(<MobileAppBar title="Home" />);

  expect(screen.getByRole('heading', { level: 1, name: 'Home' })).toBeInTheDocument();
  expect(screen.queryByRole('button')).toBeNull();
  expect(container.querySelector('.ds-app-bar__action')).toBeNull();
});
