export function ConfigPanel({ config }: { config: any }) {
  return (
    <section className="card">
      <h3>Configuration</h3>
      <pre>{JSON.stringify(config, null, 2)}</pre>
    </section>
  );
}
