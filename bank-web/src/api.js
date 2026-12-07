const GATEWAY = import.meta.env.VITE_GATEWAY_URL || 'http://localhost:8080'

async function request(method, path, body) {
  const response = await fetch(GATEWAY + path, {
    method,
    headers: { 'Content-Type': 'application/json' },
    body: body ? JSON.stringify(body) : undefined
  })
  const text = await response.text()
  if (!response.ok) throw new Error(text)
  try {
    return JSON.parse(text)
  } catch {
    return text
  }
}

export const api = {
  get: (path) => request('GET', path),
  post: (path, body) => request('POST', path, body),
  put: (path, body) => request('PUT', path, body),
  del: (path) => request('DELETE', path)
}
