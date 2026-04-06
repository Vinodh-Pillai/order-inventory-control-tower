import type { OrderLifecycle, ReconciliationResult } from '../types/models';

async function get<T>(url: string): Promise<T> {
  const response = await fetch(url, { headers: { Authorization: 'Bearer local-dev-token' } });
  if (!response.ok) throw new Error(`Request failed: ${response.status}`);
  return response.json() as Promise<T>;
}

export const api = {
  reconciliation: () => get<ReconciliationResult[]>('/api/inventory/reconciliation'),
  checkLocation: (locationId: string) =>
    fetch('/api/inventory/reconciliation/check', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', Authorization: 'Bearer local-dev-token' },
      body: JSON.stringify({ locationId })
    }).then((r) => r.json() as Promise<ReconciliationResult>),
  syncLocation: (locationId: string) =>
    fetch(`/api/inventory/reconciliation/${locationId}/sync`, { method: 'POST', headers: { Authorization: 'Bearer local-dev-token' } }),
  syncStale: () =>
    fetch('/api/inventory/reconciliation/sync/stale', { method: 'POST', headers: { Authorization: 'Bearer local-dev-token' } }),
  orderByNumber: (orderNumber: string) => get<OrderLifecycle>(`/api/orders/${orderNumber}`),
  orderByFo: (foNumber: string) => get<OrderLifecycle>(`/api/orders/fulfillment/${foNumber}`),
  configuration: () => get<any>('/api/configuration'),
  health: () => get<Record<string, { status: string; details: string }>>('/api/health')
};
