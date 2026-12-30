import type { HealthRecord, IllnessRecord, MedicationRecord } from "./record_types";
import type { User } from "./user_types";
import { Configuration } from "./config.js";

async function fetchHealthRecords(userId: number): Promise<(HealthRecord | IllnessRecord | MedicationRecord)[]> {
    try {
        const response = await fetch(`${Configuration.ServerUrl}/api/records/${userId}`, {
            credentials: "include" // Include cookies in the request
        });
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        const records = await response.json() as (HealthRecord | IllnessRecord | MedicationRecord)[];
        return records;
    } catch (error) {
        console.error("Error fetching health records:", error);
        return [];
    }
}

async function displayHealthRecords(records: (HealthRecord | IllnessRecord | MedicationRecord)[]): Promise<void> {
    const recordsTable = document.getElementById("recordsTableBody");
    if (!recordsTable) {
        console.error("Records table body element not found");
        return;
    }

    recordsTable.innerHTML = "";
    records.forEach(record => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${record.title}</td>
            <td>${record.description}</td>
            <td>${record.begin}</td>
            <td>${record.end}</td>
            <td>${record.type}</td>
        `;
        recordsTable.appendChild(row);
        row.addEventListener("click", () => {
            console.log("Record clicked:", record);
        });
    });
}

const userJson = sessionStorage.getItem("user");
if (userJson) {
    const user = JSON.parse(userJson) as User;
    const uname = document.getElementById("patientName");
    if (uname) {
        uname.textContent = user.name;
    }
    if (user.type === "patient") {
        fetchHealthRecords(user.id).then(records => {
            displayHealthRecords(records);
        });
    }
}

const addRecordButton = document.getElementById("addRecordButton");
if (addRecordButton) {
    addRecordButton.addEventListener("click", () => {
        window.location.href = "add_record.html";
    });
}

const logoutButton = document.getElementById("logoutButton");
if (logoutButton) {
    logoutButton.addEventListener("click", () => {
        sessionStorage.removeItem("user");
        window.location.href = "login.html";
    });
}   
