import { useState } from 'react';

// Initial form state keeps the reset logic in one place.
const emptyForm = {
  sku: '',
  name: '',
  category: '',
  quantity: 0,
  reorderLevel: 0,
  location: '',
};

/**
 * Form component used to add new inventory records.
 */
export default function InventoryForm({ onSubmit }) {
  const [form, setForm] = useState(emptyForm);

  /** Updates one field while preserving the rest of the form values. */
  function handleChange(event) {
    const { name, value, type } = event.target;
    setForm((current) => ({
      ...current,
      [name]: type === 'number' ? Number(value) : value,
    }));
  }

  /** Sends the normalized form data to the parent component. */
  async function handleSubmit(event) {
    event.preventDefault();
    await onSubmit({
      ...form,
      sku: form.sku.trim(),
      name: form.name.trim(),
      category: form.category.trim(),
      location: form.location.trim(),
    });
    setForm(emptyForm);
  }

  return (
    <form className="panel form-panel" onSubmit={handleSubmit}>
      <h2>Add Inventory Item</h2>
      <p className="muted">Create a new stock record in the warehouse service.</p>

      <label>
        SKU
        <input name="sku" value={form.sku} onChange={handleChange} placeholder="PALLET-100" required />
      </label>

      <label>
        Name
        <input name="name" value={form.name} onChange={handleChange} placeholder="Wooden Pallet" required />
      </label>

      <label>
        Category
        <input name="category" value={form.category} onChange={handleChange} placeholder="Storage" required />
      </label>

      <div className="field-row">
        <label>
          Quantity
          <input name="quantity" type="number" min="0" value={form.quantity} onChange={handleChange} required />
        </label>
        <label>
          Reorder Level
          <input name="reorderLevel" type="number" min="0" value={form.reorderLevel} onChange={handleChange} required />
        </label>
      </div>

      <label>
        Location
        <input name="location" value={form.location} onChange={handleChange} placeholder="Aisle D / Bin 04" required />
      </label>

      <button type="submit">Add Item</button>
    </form>
  );
}
