import type { InventoryStatus } from '../types/models';

export function StatusBadge({ status }: { status: InventoryStatus | string }) {
  return <span className={`status-badge status-${status.toLowerCase()}`}>{status.toLowerCase()}</span>;
}
