async function loginUser(email, password) {
  const res = await fetch(API_BASE + "/auth/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ email, password })
  });
  const data = await res.json();
  if (data.token) localStorage.setItem("bp_jwt", data.token);
  return data;
}

async function registerUser(name, email, password) {
  const res = await fetch(API_BASE + "/users/register", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ name, email, passwordHash: password })
  });
  return await res.json();
}
