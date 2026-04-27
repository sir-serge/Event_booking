const baseUrl = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080/api'

async function request(path, options = {}) {
  const response = await fetch(`${baseUrl}${path}`, {
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers ?? {}),
    },
    ...options,
  })

  const contentType = response.headers.get('content-type') || ''
  const payload = contentType.includes('application/json')
    ? await response.json()
    : await response.text()

  if (!response.ok) {
    const message =
      typeof payload === 'string'
        ? payload
        : payload?.error ?? 'Request failed'
    throw new Error(message)
  }

  return payload
}

export const api = {
  getEvents: () => request('/event'),
  getRegistrations: () => request('/registration'),
  createRegistration: (registration) =>
    request('/registration', {
      method: 'POST',
      body: JSON.stringify(registration),
    }),
}
