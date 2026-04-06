export type InventoryStatus = 'CHECKING' | 'SYNCED' | 'STALE' | 'SYNCING' | 'ERROR';

export interface ReconciliationResult {
  locationId: string;
  stale: boolean;
  lagMinutes: number;
  oracleLastUpdated: string;
  ociLastSynced: string;
  status: InventoryStatus;
}

export interface OrderLifecycle {
  orderNumber: string;
  status: string;
  fulfillmentOrders: Array<{
    fulfillmentOrderNumber: string;
    status: string;
    events: Array<{ stage: string; at: string; details: string }>;
  }>;
}
