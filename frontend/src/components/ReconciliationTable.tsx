import type { ReconciliationResult } from '../types/models';
import { StatusBadge } from './StatusBadge';

interface Props {
  rows: ReconciliationResult[];
  loading: boolean;
  onCheck: (locationId: string) => void;
  onSync: (locationId: string) => void;
}

export function ReconciliationTable({ rows, loading, onCheck, onSync }: Props) {
  if (loading) return <div className="card skeleton" aria-label="loading">Loading reconciliation data…</div>;
  if (!rows.length) return <div className="card">No location data available.</div>;

  return (
    <div className="card">
      <table>
        <thead>
          <tr>
            <th>Location</th><th>Oracle Updated</th><th>OCI Synced</th><th>Lag (min)</th><th>Status</th><th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {rows.map((row) => (
            <tr key={row.locationId} className={row.stale ? 'row-stale' : ''}>
              <td>{row.locationId}</td>
              <td>{new Date(row.oracleLastUpdated).toLocaleString()}</td>
              <td>{row.ociLastSynced ? new Date(row.ociLastSynced).toLocaleString() : '—'}</td>
              <td>{row.lagMinutes}</td>
              <td><StatusBadge status={row.status} /></td>
              <td>
                <button onClick={() => onCheck(row.locationId)}>Check</button>
                <button onClick={() => onSync(row.locationId)}>Push</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
