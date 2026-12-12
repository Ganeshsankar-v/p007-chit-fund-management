import type { ReactNode } from 'react';
import { NavLink } from 'react-router-dom';
import './SidebarItem.css';

type SidebarItemProps = {
  /** Figma "Sidebar item" 4:29. Active state follows the current route. */
  to: string;
  label: string;
  icon: ReactNode;
  /** Match the path exactly (so a parent route is not active on its children). */
  end?: boolean;
};

export function SidebarItem({ to, label, icon, end }: SidebarItemProps) {
  return (
    <NavLink
      to={to}
      end={end}
      className={({ isActive }) =>
        isActive ? 'ds-sidebar-item ds-sidebar-item--active' : 'ds-sidebar-item'
      }
    >
      <span className="ds-sidebar-item__icon" aria-hidden="true">
        {icon}
      </span>
      <span className="ds-sidebar-item__label">{label}</span>
      <span className="ds-sidebar-item__indicator" aria-hidden="true" />
    </NavLink>
  );
}
