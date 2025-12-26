const stockApi = 'http://localhost:8080/api/bloodstock';

function addOrUpdateStock(event) {
  event.preventDefault();
  const stock = {
    bloodGroup: document.getElementById("stockGroup").value,
    unitsAvailable: document.getElementById("unitsAvailable").value
  };

  fetch(`${stockApi}/add`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(stock)
  })
    .then(res => res.json())
    .then(data => {
      alert("Blood stock updated!");
      console.log(data);
    });
}

function getAllStocks() {
  fetch(stockApi)
    .then(res => res.json())
    .then(data => {
      const list = document.getElementById("stockList");
      list.innerHTML = "";
      data.forEach(s => {
        const item = document.createElement("li");
        item.textContent = `${s.bloodGroup}: ${s.unitsAvailable} units`;
        list.appendChild(item);
      });
    });
}
