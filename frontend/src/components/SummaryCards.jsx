/**
 * Renders high-level warehouse counts as dashboard cards.
 */
export default function SummaryCards({ summary, loading }) {
  const cards = [
    { label: 'Items', value: summary?.totalItems ?? 0 },
    { label: 'Units', value: summary?.totalUnits ?? 0 },
    { label: 'Low Stock', value: summary?.lowStockItems ?? 0 },
    { label: 'Out of Stock', value: summary?.outOfStockItems ?? 0 },
  ];

  return (
    <section className="summary-grid" aria-label="Warehouse summary">
      {cards.map((card) => (
        <article className="summary-card" key={card.label}>
          <span>{card.label}</span>
          <strong>{loading ? '...' : card.value}</strong>
        </article>
      ))}
    </section>
  );
}
