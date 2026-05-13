import { useEffect, useMemo, useState } from 'react';
import InventoryForm from './components/InventoryForm.jsx';
import InventoryTable from './components/InventoryTable.jsx';
import SummaryCards from './components/SummaryCards.jsx';
import {
  createInventoryItem,
  deleteInventoryItem,
  fetchInventoryItems,
  fetchWarehouseSummary,
} from './services/inventoryApi.js';

/**
 * Main React component that coordinates dashboard data, create actions, and deletes.
 */
export default function App() {
  const [items, setItems] = useState([]);
  const [summary, setSummary] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  /** Loads table rows and dashboard summary in parallel for a faster page refresh. */
  async function loadDashboard() {
    setLoading(true);
    setError('');
    try {
      const [inventoryItems, warehouseSummary] = await Promise.all([
        fetchInventoryItems(),
        fetchWarehouseSummary(),
      ]);
      setItems(inventoryItems);
      setSummary(warehouseSummary);
    } catch (apiError) {
      setError(apiError.message);
    } finally {
      setLoading(false);
    }
  }

  // Fetch initial dashboard data when the component first appears on screen.
  useEffect(() => {
    loadDashboard();
  }, []);

  /** Sends a create request and refreshes dashboard data after success. */
  async function handleCreate(item) {
    setError('');
    try {
      await createInventoryItem(item);
      await loadDashboard();
    } catch (apiError) {
      setError(apiError.message);
    }
  }

  /** Deletes a row and refreshes dashboard data after success. */
  async function handleDelete(id) {
    setError('');
    try {
      await deleteInventoryItem(id);
      await loadDashboard();
    } catch (apiError) {
      setError(apiError.message);
    }
  }

  // Memoize low-stock rows so filtering does not rerun on unrelated renders.
  const attentionItems = useMemo(
    () => items.filter((item) => item.status !== 'IN_STOCK'),
    [items],
  );

  return (
    <main className="app-shell">
      <section className="hero">
        <div>
          <p className="eyebrow">Learning Microservice Project</p>
          <h1>Warehouse Management System</h1>
          <p className="hero-copy">
            Track stock levels, storage locations, and reorder alerts from a Java Spring Boot API
            and a React frontend running together in Docker.
          </p>
        </div>
      </section>

      {error && <div className="alert" role="alert">{error}</div>}

      <SummaryCards summary={summary} loading={loading} />

      <section className="grid-layout">
        <InventoryForm onSubmit={handleCreate} />
        <div className="panel">
          <h2>Needs Attention</h2>
          <p className="muted">Items that are low stock or out of stock.</p>
          <ul className="attention-list">
            {attentionItems.map((item) => (
              <li key={item.id}>
                <strong>{item.sku}</strong>
                <span>{item.name}</span>
                <em>{item.status.replaceAll('_', ' ')}</em>
              </li>
            ))}
            {!attentionItems.length && <li>All inventory levels look healthy.</li>}
          </ul>
        </div>
      </section>

      <InventoryTable items={items} loading={loading} onDelete={handleDelete} />
    </main>
  );
}
