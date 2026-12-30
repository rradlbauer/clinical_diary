import { Configuration } from "./config.js";
import { healthRecords, type HealthRecord, type IllnessRecord, type MedicationRecord } from "./record_types.js";
import type { User, Patient } from "./user_types.js";

const jsonuser = sessionStorage.getItem("user");
if (!jsonuser) {
    alert("No user found in session storage. Please log in first.");
    window.location.href = "login.html";
}

const user = JSON.parse(jsonuser!) as User;
if (user.type !== "patient") {
    alert("Only patients can add records. Please log in as a patient.");
    window.location.href = "login.html";
}



//============== display the form fields based on the selected record type ==============
// function to switch the displayed fields based on the selected record type
function switchRecordType(): void {
    // get the selected record type from the radio buttons
    const type = ((document.querySelector("input[name='recordType']:checked") as HTMLInputElement)?.value);
    console.log(`Selected record type: ${type}`);
    // hide all type-specific fields
    const type_specific_fields = document.querySelectorAll(`.specific`) as NodeListOf<HTMLElement>;
    for (const field of type_specific_fields) {
        field.style.display = "none";
    }
    // show the fields for the selected specific record type
    for (const field of document.querySelectorAll(`.specific.${type}`) as NodeListOf<HTMLElement>) {
        field.style.display = "block";
    }
}

// add event listeners to the radio buttons to switch the displayed fields when the selection changes
const radioButtons = document.querySelectorAll("input[name='recordType']") as NodeListOf<HTMLInputElement>;
for (const rb of radioButtons) {
    rb.addEventListener("change", switchRecordType);
}

//==================== fill the medication cause dropdown with illness records ==========================
async function fillMedicationCauseDropdown() {
    const causeDropdown = document.getElementById("reason") as HTMLSelectElement;
    causeDropdown.innerHTML = '<option value="">Select a reason</option>'; // reset the dropdown

    const healthRecordsResponse = await fetch(`${Configuration.ServerUrl}/api/records/${user.id}`, {
        credentials: "include" // Include cookies in the request
    });
    if (!healthRecordsResponse.ok) {
        console.error(`Failed to fetch health records: ${healthRecordsResponse.status}`);
        return;
    }
    const healthRecords = await healthRecordsResponse.json() as HealthRecord[];

    for (const record of healthRecords) {
        if (record.type === 'illness') {
            record.begin = new Date(record.begin);
            if (record.end) {
                record.end = new Date(record.end);
            }
            const option = document.createElement("option");
            // select options have a value which we populate with the illness record's ID, 
            // and the text content shows the title and date range of the illness
            option.value = record.id.toString();
            option.textContent = record.title + " (" + record.begin.toLocaleDateString()
                + " - " + (record.end ? record.end.toLocaleDateString() : "ongoing") + ")";
            causeDropdown.appendChild(option);
        }
    }
}

//===================== send a new record to server ==========================
async function sendRecordToServer(record: HealthRecord | IllnessRecord | MedicationRecord): Promise<void> {
    try {
        const response = await fetch(`${Configuration.ServerUrl}/api/records/${user.id}`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(record),
            credentials: "include" // Include cookies in the request
        });
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        const savedRecord = await response.json() as HealthRecord | IllnessRecord | MedicationRecord;
        console.log("Record saved successfully:", savedRecord);
    } catch (error) {
        console.error("Error sending record to server:", error);
        throw error;
    }
}

//================== handle save event ==================
// function to save the record when the save button is clicked
async function saveRecord(e: Event) {
    // prevent the default form submission behavior
    // which would cause the page to reload and lose the data in the healthRecords array
    e.preventDefault();

    // check if record type is selected
    if (!document.querySelector("input[name='recordType']:checked")) {
        console.log("No record type selected.");
        alert("Please select a record type.");
        return;
    }

    // check if the form is valid before proceeding - see checkFormValidity() function below
    if (!checkFormValidity()) {
        console.log("Form is invalid. Please fill in all required fields.");
        alert("Form is invalid. Please fill in all required fields.");
        return;
    }

    const type = ((document.querySelector("input[name='recordType']:checked") as HTMLInputElement)?.value);
    console.log(`Saving record of type: ${type}`);

    // create a base record object with common fields
    let record: HealthRecord | IllnessRecord | MedicationRecord = {
        id: 0,
        type: type as 'illness' | 'medication' | 'treatment' | 'vaccination',
        title: (document.getElementById("title") as HTMLInputElement).value,
        description: (document.getElementById("description") as HTMLInputElement).value,
        // convert the date strings from the input fields to Date objects
        begin: new Date((document.getElementById("begin") as HTMLInputElement).value),
        end: (document.getElementById("end") as HTMLInputElement).value ? new Date((document.getElementById("end") as HTMLInputElement).value) : undefined,
        comments: (document.getElementById("comments") as HTMLInputElement).value
    };

    // now add the type-specific fields based on the selected record type
    switch (type) {
        case 'illness':
            record = {
                ...record,  // spread the base record fields
                severity: parseInt((document.getElementById("severity") as HTMLInputElement).value),
                symptoms: (document.getElementById("symptoms") as HTMLInputElement).value
            };
            break;
        case 'medication':
            const causeId = (document.getElementById("reason") as HTMLSelectElement).value ? parseInt((document.getElementById("reason") as HTMLSelectElement).value) : undefined;
            record = {
                ...record,  // spread the base record fields
                medicationName: (document.getElementById("medicationName") as HTMLInputElement).value,
                dosage: (document.getElementById("dosage") as HTMLInputElement).value,
                cause: causeId ? { id: causeId, type: 'illness' } as IllnessRecord : undefined
            };
            break;
        case 'treatment':
            // not yet implemented, but you can add treatment-specific fields here if needed
            break;
        case 'vaccination':
            // not yet implemented, but you can add vaccination-specific fields here if needed
            break;
    }

    await sendRecordToServer(record); // send the record to the server for saving
    window.location.href = "records.html"; // redirect to the records page after saving
}

// function to check if all required fields are filled in
function checkFormValidity(): boolean {
    const requiredFields = document.querySelectorAll("input[required], textarea[required]") as NodeListOf<HTMLInputElement | HTMLTextAreaElement>;
    for (const field of requiredFields) {
        if (field.checkVisibility() && !field.value.trim()) {
            return false; // if any required field is empty, return false
        }
    }
    return true;
}

// add event listener to the save button to call the saveRecord function when clicked
document.getElementById("saveButton")?.addEventListener("click", saveRecord);






fillMedicationCauseDropdown(); // call the function to populate the dropdown

switchRecordType(); // call the function once to set the initial state of the form fields