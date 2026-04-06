import { useState } from 'react';
import { api } from '../api/client';
import type { OrderLifecycle } from '../types/models';
import { LifecycleTimeline } from '../components/LifecycleTimeline';
import { ErrorPanel } from '../components/ErrorPanel';

export function OrdersPage() {
  const [searchType, setSearchType] = useState<'order' | 'fo'>('order');
  const [value, setValue] = useState('');
  const [data, setData] = useState<OrderLifecycle | null>(null);
  const [error, setError] = useState<string | null>(null);

  const search = async () => {
    setError(null);
    try {
      const result = searchType === 'order' ? await api.orderByNumber(value) : await api.orderByFo(value);
      setData(result);
    } catch (e) {
      setError((e as Error).message);
    }
  };

  return (
    <div className="stack">
      <section className="card toolbar">
        <select value={searchType} onChange={(e) => setSearchType(e.target.value as 'order' | 'fo')}>
          <option value="order">Order Number</option>
          <option value="fo">Fulfillment Order</option>
        </select>
        <input value={value} onChange={(e) => setValue(e.target.value)} placeholder="Enter value" />
        <button onClick={() => void search()}>Search</button>
      </section>
      {error ? <ErrorPanel message={error} /> : null}
      {data ? <LifecycleTimeline lifecycle={data} /> : <div className="card">Search for an order to view lifecycle timeline.</div>}
    </div>
  );
}
