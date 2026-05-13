// API base URL can be changed for local development without editing source code.
const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || '/api';

/**
 * Reads and parses a JSON response while turning HTTP errors into useful messages.
 * @param {Response} response browser fetch response
 * @returns {Promise<unknown>} parsed response body
 */
async function parseResponse(response) {
  const body = response.status === 204 ? null : await response.json();

  if (!response.ok) {
    const message = body?.message || `Request failed with status ${response.status}`;
    throw new Error(message);
  }

  return body;
}

/** Fetches all inventory items from the backend service. */
export async function fetchInventoryItems() {
  const response = await fetch(`${API_BASE_URL}/inventory`);
  return parseResponse(response);
}

/** Fetches aggregate warehouse counts for dashboard cards. */
export async function fetchWarehouseSummary() {
  const response = await fetch(`${API_BASE_URL}/inventory/summary`);
  return parseResponse(response);
}

/** Creates a new inventory item in the backend database. */
export async function createInventoryItem(item) {
  const response = await fetch(`${API_BASE_URL}/inventory`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(item),
  });
  return parseResponse(response);
}

/** Deletes an inventory item by id. */
export async function deleteInventoryItem(id) {
  const response = await fetch(`${API_BASE_URL}/inventory/${id}`, {
    method: 'DELETE',
  });
  return parseResponse(response);
}
