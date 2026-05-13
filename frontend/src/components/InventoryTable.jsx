/**
 * Returns a readable badge label for backend enum values.
 */
function formatStatus(status) {
  return status.replaceAll('_', ' ');
}

/**
 * Displays warehouse inventory in a table with simple delete actions.
 */
export default function InventoryTable({ items, loading, onDelete }) {
  if (loading) {
    return <section className="panel">Loading inventory...</section>;
  }

  return (
    <section className="panel table-panel">
      <div className="table-heading">
        <div>
          <h2>Inventory Catalog</h2>
          <p className="muted">Live data from the Spring Boot microservice.</p>
        </div>
      </div>

      <div className="table-scroll">
        <table>
          <thead>
            <tr>
              <th>SKU</th>
              <th>Name</th>
              <th>Category</th>
              <th>Qty</th>
              <th>Reorder</th>
              <th>Location</th>
              <th>Status</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id}>
                <td>{item.sku}</td>
                <td>{item.name}</td>
                <td>{item.category}</td>
                <td>{item.quantity}</td>
                <td>{item.reorderLevel}</td>
                <td>{item.location}</td>
                <td>
                  <span className={`status status-${item.status.toLowerCase().replaceAll('_', '-')}`}>
                    {formatStatus(item.status)}
                  </span>
                </td>
                <td>
                  <button className="danger" type="button" onClick={() => onDelete(item.id)}>
                    Delete
                  </button>
                </td>
              </tr>
            ))}
            {!items.length && (
              <tr>
                <td colSpan="8">No inventory items found.</td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}
