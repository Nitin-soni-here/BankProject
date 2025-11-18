const API_BASE = "http://localhost:8080/api";

async function apiFetch(path, method = "GET", body) {
  const token = localStorage.getItem("bp_jwt");
  const headers = { "Content-Type": "application/json" };
  if (token) headers["Authorization"] = "Bearer " + token;

  const res = await fetch(API_BASE + path, {
    method,
    headers,
    body: body ? JSON.stringify(body) : undefined
  });
  return await res.json();
}
