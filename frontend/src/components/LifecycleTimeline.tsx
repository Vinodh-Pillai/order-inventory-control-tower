import type { OrderLifecycle } from '../types/models';

export function LifecycleTimeline({ lifecycle }: { lifecycle: OrderLifecycle }) {
  return (
    <section className="card">
      <h3>Order {lifecycle.orderNumber}</h3>
      {lifecycle.fulfillmentOrders.map((fo) => (
        <div key={fo.fulfillmentOrderNumber} className="timeline-group">
          <h4>{fo.fulfillmentOrderNumber} • {fo.status}</h4>
          <ol className="timeline">
            {fo.events.map((event) => (
              <li key={`${fo.fulfillmentOrderNumber}-${event.stage}`}>
                <strong>{event.stage}</strong>
                <span>{new Date(event.at).toLocaleString()}</span>
                <p>{event.details}</p>
              </li>
            ))}
          </ol>
        </div>
      ))}
    </section>
  );
}
