
const API_URL = "http://localhost:8080/api/fitness-equipment";

const form = document.getElementById("equipmentForm");

// Display message
function showMessage(message, isError = false) {
    const msg = document.getElementById("message");
    msg.textContent = message;
    msg.style.color = isError ? "red" : "green";
}

// Reset form
function resetForm() {
    form.reset();
    document.getElementById("equipmentId").value = "";
    document.getElementById("formTitle").textContent =
        "Add Fitness Equipment";
    document.getElementById("submitBtn").textContent =
        "Add Equipment";
}

// POST - Add equipment
// PUT - Update equipment
form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const id = document.getElementById("equipmentId").value;

    const equipment = {
        equipmentName: document.getElementById("equipmentName").value,
        equipmentCategory: document.getElementById("equipmentCategory").value,
        brand: document.getElementById("brand").value,
        equipmentCode: document.getElementById("equipmentCode").value,
        rentalPricePerDay: Number(document.getElementById("rentalPricePerDay").value),
        availableQuantity: Number(document.getElementById("availableQuantity").value),
        equipmentCondition: document.getElementById("equipmentCondition").value,
        availabilityStatus: document.getElementById("availabilityStatus").value === "true"
    };

    try {
        const response = await fetch(
            id ? `${API_URL}/${id}` : API_URL,
            {
                method: id ? "PUT" : "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(equipment)
            }
        );

        if (!response.ok) {
            throw new Error(await response.text());
        }

        showMessage(
            id ? "Equipment updated successfully!" :
                 "Equipment added successfully!"
        );

        resetForm();
        loadEquipment();

    } catch (error) {
        showMessage(error.message || "Something went wrong", true);
    }
});

// GET - Get all equipment
async function loadEquipment() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch equipment");
        }

        const data = await response.json();
        displayEquipment(data);

    } catch (error) {
        showMessage(error.message, true);
    }
}

// Display equipment in table
function displayEquipment(data) {
    const table = document.getElementById("equipmentTable");

    table.innerHTML = "";

    data.forEach(item => {
        const row = document.createElement("tr");

        const values = [
            item.equipmentId,
            item.equipmentName,
            item.equipmentCategory,
            item.brand,
            item.equipmentCode,
            item.rentalPricePerDay,
            item.availableQuantity,
            item.equipmentCondition,
            item.availabilityStatus ? "Available" : "Not Available"
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "edit";
        editButton.addEventListener("click", () => editEquipment(item.equipmentId));

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete";
        deleteButton.addEventListener("click", () => deleteEquipment(item.equipmentId));

        actionCell.append(editButton, deleteButton);
        row.appendChild(actionCell);

        table.appendChild(row);
    });
}

// GET - Search equipment by ID
async function searchEquipment() {
    const id = document.getElementById("searchId").value;

    if (!id) {
        showMessage("Please enter an equipment ID", true);
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Equipment not found");
        }

        const data = await response.json();
        displayEquipment([data]);

    } catch (error) {
        showMessage(error.message, true);
    }
}

// GET - Load equipment details into form for editing
async function editEquipment(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Equipment not found");
        }

        const item = await response.json();

        document.getElementById("equipmentId").value = item.equipmentId;
        document.getElementById("equipmentName").value = item.equipmentName;
        document.getElementById("equipmentCategory").value = item.equipmentCategory;
        document.getElementById("brand").value = item.brand;
        document.getElementById("equipmentCode").value = item.equipmentCode;
        document.getElementById("rentalPricePerDay").value = item.rentalPricePerDay;
        document.getElementById("availableQuantity").value = item.availableQuantity;
        document.getElementById("equipmentCondition").value = item.equipmentCondition;
        document.getElementById("availabilityStatus").value =
            String(item.availabilityStatus);

        document.getElementById("formTitle").textContent =
            "Update Fitness Equipment";

        document.getElementById("submitBtn").textContent =
            "Update Equipment";

        window.scrollTo({ top: 0, behavior: "smooth" });

    } catch (error) {
        showMessage(error.message, true);
    }
}

// DELETE - Delete equipment
async function deleteEquipment(id) {
    if (!confirm("Are you sure you want to delete this equipment?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete equipment");
        }

        showMessage("Equipment deleted successfully!");
        loadEquipment();

    } catch (error) {
        showMessage(error.message, true);
    }
}

// Load all equipment when page opens
document.addEventListener("DOMContentLoaded", loadEquipment);
