import type { ReactNode } from 'react';
import { NavLink } from 'react-router-dom';
import './BottomNavItem.css';

type BottomNavItemProps = {
  /** Figma "Bottom nav item" 4:44 (Default 4:30, Active 4:37). Active state follows the current route. */
  to: string;
  label: string;
  icon: ReactNode;
  /** Match the path exactly (so a parent route is not active on its children). */
  end?: boolean;
};

export function BottomNavItem({ to, label, icon, end }: BottomNavItemProps) {
  return (
    <NavLink
      to={to}
      end={end}
      className={({ isActive }) =>
        isActive ? 'ds-bottom-nav-item ds-bottom-nav-item--active' : 'ds-bottom-nav-item'
      }
    >
      <span className="ds-bottom-nav-item__pill" aria-hidden="true">
        <span className="ds-bottom-nav-item__icon">{icon}</span>
      </span>
      <span className="ds-bottom-nav-item__label">{label}</span>
    </NavLink>
  );
}
