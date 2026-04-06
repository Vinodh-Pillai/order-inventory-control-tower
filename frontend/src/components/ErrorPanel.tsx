export function ErrorPanel({ message }: { message: string }) {
  return <div className="card error">{message}</div>;
}
