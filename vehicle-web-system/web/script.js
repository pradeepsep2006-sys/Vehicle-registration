document.addEventListener('DOMContentLoaded', () => {
    const vehicleForm = document.getElementById('vehicleForm');
    const vehicleTableBody = document.getElementById('vehicleTableBody');
    const refreshBtn = document.getElementById('refreshBtn');

    // Fetch and display vehicles
    async function fetchVehicles() {
        const response = await fetch('/api/vehicles');
        const vehicles = await response.json();
        
        vehicleTableBody.innerHTML = '';
        vehicles.forEach(v => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${v.id}</td>
                <td><strong>${v.registrationNumber}</strong></td>
                <td>${v.ownerName}</td>
                <td><span class="badge">${v.vehicleType}</span></td>
                <td>${v.model}</td>
                <td><button class="delete-btn" onclick="deleteVehicle(${v.id})">Delete</button></td>
            `;
            vehicleTableBody.appendChild(row);
        });
    }

    // Add new vehicle
    vehicleForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        
        const data = {
            registrationNumber: document.getElementById('regNo').value,
            ownerName: document.getElementById('ownerName').value,
            vehicleType: document.getElementById('vehicleType').value,
            model: document.getElementById('model').value
        };

        const response = await fetch('/api/vehicles', {
            method: 'POST',
            body: JSON.stringify(data),
            headers: { 'Content-Type': 'application/json' }
        });

        if (response.ok) {
            vehicleForm.reset();
            fetchVehicles();
        }
    });

    // Global delete function
    window.deleteVehicle = async (id) => {
        if (confirm('Are you sure you want to delete this record?')) {
            await fetch(`/api/vehicles?id=${id}`, { method: 'DELETE' });
            fetchVehicles();
        }
    };

    refreshBtn.addEventListener('click', fetchVehicles);

    // Initial load
    fetchVehicles();
});
