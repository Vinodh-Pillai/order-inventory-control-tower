import { useEffect, useState } from 'react';
import { api } from '../api/client';
import { ConfigPanel } from '../components/ConfigPanel';
import { ErrorPanel } from '../components/ErrorPanel';

export function ConfigurationPage() {
  const [config, setConfig] = useState<any>(null);
  const [health, setHealth] = useState<any>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    Promise.all([api.configuration(), api.health()])
      .then(([cfg, h]) => {
        setConfig(cfg);
        setHealth(h);
      })
      .catch((e) => setError((e as Error).message));
  }, []);

  if (error) return <ErrorPanel message={error} />;
  if (!config) return <div className="card skeleton">Loading configuration…</div>;

  return (
    <div className="stack">
      <ConfigPanel config={config} />
      <section className="card">
        <h3>System Health</h3>
        <pre>{JSON.stringify(health, null, 2)}</pre>
      </section>
    </div>
  );
}
