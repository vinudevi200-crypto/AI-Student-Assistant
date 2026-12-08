export const API_BASE =
  ['localhost', '127.0.0.1'].includes(window.location.hostname) &&
  window.location.port === '5500'
    ? `http://${window.location.hostname}:8080/api`
    : '/api';

export async function api(path, options = {}) {
  const response = await fetch(API_BASE + path, {
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers || {})
    },
    ...options
  });

  if (!response.ok) {
    let body = {};
    try {
      body = await response.json();
    } catch {}

    throw new Error(body.message || `Request failed (${response.status})`);
  }

  if (response.status === 204) return null;
  return response.json();
}
