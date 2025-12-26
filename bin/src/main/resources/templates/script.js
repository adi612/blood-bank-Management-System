const apiBase = 'http://localhost:8080/api';

// Auth Functions
function signUp(event) {
  event.preventDefault();
  const user = {
    username: document.getElementById("username").value,
    password: document.getElementById("password").value
  };

  fetch(`${apiBase}/users/signup`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(user)
  })
    .then(res => res.text())
    .then(msg => alert(msg))
    .catch(err => console.error(err));
}

function login(event) {
  event.preventDefault();
  const credentials = {
    username: document.getElementById("loginUsername").value,
    password: document.getElementById("loginPassword").value
  };

  fetch(`${apiBase}/users/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(credentials)
  })
    .then(res => res.text())
    .then(msg => {
      if (msg === "Login successful") {
        localStorage.setItem("loggedIn", "true");
        window.location.href = "index.html";
      } else {
        alert(msg);
      }
    })
    .catch(err => console.error(err));
}

// Donor Functions
function addDonor(event) {
  event.preventDefault();
  const donor = {
    name: document.getElementById("name").value,
    bloodGroup: document.getElementById("bloodGroup").value,
    contact: document.getElementById("contact").value,
    lastDonationDate: document.getElementById("lastDonationDate").value
  };

  fetch(`${apiBase}/donors/add`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(donor)
  })
    .then(res => res.json())
    .then(data => {
      alert("Donor added!");
      getAllDonors();
    });
}

function getAllDonors() {
  fetch(`${apiBase}/donors`)
    .then(res => res.json())
    .then(data => {
      const list = document.getElementById("donorList");
      list.innerHTML = "";
      data.forEach(d => {
        const row = document.createElement("tr");
        row.innerHTML = `
          <td>${d.name}</td>
          <td>${d.bloodGroup}</td>
          <td>${d.contact}</td>
          <td>${formatDate(d.lastDonationDate)}</td>
        `;
        list.appendChild(row);
      });
    });
}

function searchDonors() {
  const group = document.getElementById("searchGroup").value;
  fetch(`${apiBase}/donors/group/${group}`)
    .then(res => res.json())
    .then(data => {
      const results = document.getElementById("searchResults");
      results.innerHTML = "";
      data.forEach(d => {
        const row = document.createElement("tr");
        row.innerHTML = `
          <td>${d.name}</td>
          <td>${d.bloodGroup}</td>
          <td>${d.contact}</td>
          <td>${formatDate(d.lastDonationDate)}</td>
        `;
        results.appendChild(row);
      });
    });
}

function formatDate(dateStr) {
  const date = new Date(dateStr);
  return date.toLocaleDateString("en-GB", {
    day: "2-digit",
    month: "short",
    year: "numeric"
  });
}

// Blood Stock Functions
function addStock(event) {
  event.preventDefault();
  const stock = {
    bloodGroup: document.getElementById("stockGroup").value,
    unitsAvailable: document.getElementById("unitsAvailable").value
  };

  fetch(`${apiBase}/bloodstock/add`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(stock)
  })
    .then(res => res.json())
    .then(data => {
      alert("Stock updated!");
      getAllStock();
    });
}

function getAllStock() {
  fetch(`${apiBase}/bloodstock`)
    .then(res => res.json())
    .then(data => {
      const list = document.getElementById("stockList");
      if (list) {
        list.innerHTML = "";
        data.forEach(s => {
          const item = document.createElement("li");
          item.textContent = `${s.bloodGroup}: ${s.unitsAvailable} units`;
          list.appendChild(item);
        });
      }
    });
}

// Auto-load data on page load
window.onload = function () {
  getAllDonors();
  getAllStock();
};
