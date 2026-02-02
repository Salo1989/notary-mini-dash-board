const API = "http://localhost:4567";

// ---------- helpers ----------
const el = (id) => document.getElementById(id);

// ---------- on load ----------
document.addEventListener("DOMContentLoaded", () => {
  loadAppointments();
});

// ---------- load appointments ----------
function loadAppointments() {
  fetch(`${API}/appointments`)
    .then(res => res.json())
    .then(data => renderAppointments(data))
    .catch(err => {
      console.error(err);
      alert("Failed to load appointments");
    });
}

// ---------- add appointment ----------
el("btnAddAppointment").addEventListener("click", () => {
  const clientId = el("appointmentClient").value;
  const date = el("appointmentDate").value;
  const type = el("appointmentType").value;
  const notes = el("appointmentNotes").value;

  if (!clientId || !date) {
    alert("Client and date are required");
    return;
  }

  const payload = {
    clientId: clientId,
    date: date,
    type: type.toUpperCase().replace(" ", "_"),
    notes: notes
  };

  fetch(`${API}/appointments`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload)
  })
    .then(res => {
      if (!res.ok) throw new Error("Server error");
      return res.json();
    })
    .then(() => {
      el("appointmentNotes").value = "";
      loadAppointments();
    })
    .catch(err => {
      console.error(err);
      alert("Failed to add appointment");
    });
});

// ---------- render ----------
function renderAppointments(list) {
  const tbody = el("appointmentsTable");
  tbody.innerHTML = "";

  list.forEach(a => {
    const tr = document.createElement("tr");

    tr.innerHTML = `
      <td>${a.id}</td>
      <td>${a.client.name}</td>
      <td>${a.date}</td>
      <td>${a.type}</td>
      <td>${a.status}</td>
      <td>-</td>
    `;

    tbody.appendChild(tr);
  });
}

