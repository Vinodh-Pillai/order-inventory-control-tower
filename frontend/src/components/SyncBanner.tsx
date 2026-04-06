export function SyncBanner({ syncingCount }: { syncingCount: number }) {
  return (
    <section className="card sync-banner">
      <strong>Active Sync Queue</strong>
      <p>{syncingCount > 0 ? `${syncingCount} locations are processing` : 'No locations currently syncing'}</p>
    </section>
  );
}
