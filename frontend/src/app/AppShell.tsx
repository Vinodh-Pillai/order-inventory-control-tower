import { NavLink, Route, Routes } from 'react-router-dom';
import { InventoryPage } from '../pages/InventoryPage';
import { OrdersPage } from '../pages/OrdersPage';
import { ConfigurationPage } from '../pages/ConfigurationPage';

export function AppShell() {
  return (
    <div className="app-root">
      <header className="sticky-navbar">
        <div className="brand">Control Tower</div>
        <nav>
          <NavLink to="/">Inventory</NavLink>
          <NavLink to="/orders">Orders</NavLink>
          <NavLink to="/configuration">Configuration</NavLink>
        </nav>
        <div className="health-pill">System nominal</div>
      </header>
      <main className="content">
        <Routes>
          <Route path="/" element={<InventoryPage />} />
          <Route path="/orders" element={<OrdersPage />} />
          <Route path="/configuration" element={<ConfigurationPage />} />
        </Routes>
      </main>
    </div>
  );
}
