import { useEffect, useMemo, useState } from 'react';
import { api } from '../api/client';
import type { ReconciliationResult } from '../types/models';
import { ReconciliationTable } from '../components/ReconciliationTable';
import { SyncBanner } from '../components/SyncBanner';
import { ErrorPanel } from '../components/ErrorPanel';

export function InventoryPage() {
  const [rows, setRows] = useState<ReconciliationResult[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const load = async () => {
    setLoading(true);
    setError(null);
    try {
      setRows(await api.reconciliation());
    } catch (e) {
      setError((e as Error).message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    void load();
  }, []);

  const syncingCount = useMemo(() => rows.filter((r) => r.status === 'SYNCING').length, [rows]);

  return (
    <div className="stack">
      <SyncBanner syncingCount={syncingCount} />
      <section className="card toolbar">
        <button onClick={() => void load()}>Check all locations</button>
        <button onClick={() => void api.syncStale()}>Push all stale</button>
      </section>
      {error ? <ErrorPanel message={error} /> : null}
      <ReconciliationTable
        rows={rows}
        loading={loading}
        onCheck={(locationId) => void api.checkLocation(locationId).then((row) => setRows((prev) => prev.map((p) => p.locationId === locationId ? row : p)))}
        onSync={(locationId) => void api.syncLocation(locationId)}
      />
    </div>
  );
}
