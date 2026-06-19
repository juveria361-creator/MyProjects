// Sample Data (from previous 100 records)
let students = []; //You can paste your 100 records here
let editingStudentId = null;

let currentPage = 1;
const recordsPerPage = 15;

// Render Table
function renderTable() {

    const tbody = document.getElementById('studentsTable');

    const start = (currentPage - 1) * recordsPerPage;
    const end = start + recordsPerPage;

    const pageStudents = students.slice(start, end);

    tbody.innerHTML = pageStudents.map(s => `
        <tr class="hover:bg-gray-50">
            <td class="px-6 py-4"><input type="checkbox"></td>
            <td class="px-6 py-4 font-medium">#${s.id}</td>
            <td class="px-6 py-4">${s.first_name} ${s.last_name}</td>
            <td class="px-6 py-4 text-gray-600">${s.emailId}</td>
            <td class="px-6 py-4 font-semibold">${s.gpa}</td>
            <td class="px-6 py-4">
                <span class="px-3 py-1 rounded-full text-sm ${
                    s.status === 'active'
                    ? 'bg-green-100 text-green-700'
                    : s.status === 'graduated'
                    ? 'bg-blue-100 text-blue-700'
                    : 'bg-red-100 text-red-700'
                }">
                    ${s.status}
                </span>
            </td>
            <td class="px-6 py-4">
                <button onclick="editStudent(${s.id})" class="text-blue-600 mr-3">
                    <i class="fas fa-edit"></i>
                </button>
                <button onclick="deleteStudent(${s.id})" class="text-red-600">
                    <i class="fas fa-trash"></i>
                </button>
            </td>
        </tr>
    `).join('');

    renderPagination();
}

function renderPagination() {

    const totalPages = Math.ceil(students.length / recordsPerPage);

    const pagination = document.getElementById("pagination");

    let html = "";

    html += `
        <button
            onclick="changePage(${currentPage - 1})"
            ${currentPage === 1 ? "disabled" : ""}
            class="px-3 py-1 border rounded">
            Previous
        </button>
    `;

    for(let i = 1; i <= totalPages; i++) {

        html += `
            <button
                onclick="changePage(${i})"
                class="px-3 py-1 border rounded
                ${i === currentPage ? 'bg-blue-600 text-white' : ''}">
                ${i}
            </button>
        `;
    }

    html += `
        <button
            onclick="changePage(${currentPage + 1})"
            ${currentPage === totalPages ? "disabled" : ""}
            class="px-3 py-1 border rounded">
            Next
        </button>
    `;

    pagination.innerHTML = html;
}

function changePage(page) {

    const totalPages = Math.ceil(students.length / recordsPerPage);

    if(page < 1 || page > totalPages) {
        return;
    }

    currentPage = page;

    renderTable();
}

async function getAllStudents() {
    try {
        const response = await fetch("http://localhost:8080/api/allStudents"); // Your API URL

        if (!response.ok) {
            throw new error("Failed to fetch students");
        }

        const result = await response.json();

        console.log(result);

        students = result.data || [];
        currentPage = 1;
        renderTable();
    } catch (error) {
        console.error(error);
        alert("Error fetching students");
    }
}

async function saveStudent() {
        const student = {
            first_name:document.getElementById("first_name").value.trim(),
            last_name:document.getElementById("last_name").value.trim(),
            emailId:document.getElementById("email").value.trim(),
            bDate:document.getElementById("date_of_birth").value,
            phoneNo:document.getElementById("phone").value.trim(),
            address:document.getElementById("address").value.trim(),
            gpa:document.getElementById("gpa").value,
            status:document.getElementById("status").value
        };

        if(!validateStudent(student)){
            return;
        }

    try {
        let url= "http://localhost:8080/api/students";
        let method = "POST";

        if(editingStudentId !== null){
            url =  `http://localhost:8080/api/students/${editingStudentId}`;
            method = "PUT"
        }
        const response = await fetch( url, {
            method : method,
            headers:{
                "Content-type":"application/json"
            },
            body: JSON.stringify(student)

        });

        const result = await response.json();
        console.log(result);

        if(!response.ok){
            throw new Error(result.message || "Failed to save student");
        }

        if (result.success === false) {
            alert(result.message);
            console.log(result.errors);
            return;
        }

        alert(result.message);
            

        editingStudentId=null

        closeModal();
        getAllStudents();
        
    } catch (error) {
        console.log(error);
        alert("Error adding student!");
        
    }
}

// Modal Functions
function showCreateModal() {
    editingStudentId = null;
    document.getElementById('modalTitle').textContent = "Add New Student";
    clearForm();
    document.getElementById('studentModal').classList.remove('hidden');
}

function showBulkCreateModal() {
    alert("Upload your .csv file");
    document.getElementById("bulkModal").classList.remove("hidden");
}

function closeBulkModal() {
    document.getElementById("bulkModal").classList.add("hidden");
}

async function uploadBulkStudents() {
    const fileInput = document.getElementById("bulkFile");

    if (fileInput.files.length === 0) {
        alert("Please upload csv file");
        return;
    }

    const formData = new FormData();
    formData.append("file", fileInput.files[0]);

    try {
        const response = await fetch("http://localhost:8080/api/students/bulk", {
            method: "POST",
            body: formData
        });

        if (!response.ok) {
            const msg = await response.text();
            throw new Error(msg);
        }

        //    const data = await response.json();
        //     console.log(data);
        //     alert(JSON.stringify(data, null, 2));

        // closeBulkModal();
        // getAllStudents();

        const data = await response.json();
        //const dataJson = JSON.stringify(data, null, 2);
        console.log(data);
        let msg = `
        Created: ${data.created}
        Failed: ${data.failed}
        `;
        console.log("this is console 1"+msg);

        if (data.errors && data.errors.length > 0) {
            msg += "\nErrors:\n\n";
            console.log("this is inside if console" + msg)

            data.errors.forEach(error => {
            msg += `Row: ${error.index}\n`;
             msg += `Field: ${error.field}\n`;
             msg += `Message: ${error.errormessage}\n\n`;
        });
        console.log("this is after for loop console"+msg)
        }else {
            msg = data.message ;
        }

        closeBulkModal();
        openMsgPopup(data.message, msg);

        getAllStudents();

    } catch (error) {
        console.Error(error);
        alert("Error uploading students")
    }

}

function openMsgPopup(title,message) {
    document.getElementById("popupTitle").innerText = title;
    document.getElementById("popupMsg").innerText = message;
    document.getElementById("msgPopup").classList.remove("hidden");
}

function closeMsgPopup() {
    document.getElementById("msgPopup").classList.add("hidden");

}

function closeModal() {
    document.getElementById('studentModal').classList.add('hidden');
}

function clearForm() {
    document.getElementById('first_name').value = '';
    document.getElementById('last_name').value = '';
    document.getElementById('email').value = '';
    document.getElementById('date_of_birth').value = '';
    document.getElementById('phone').value = '+91-';
    document.getElementById('address').value = '';
    document.getElementById('gpa').value = '';
    document.getElementById('status').value = 'active';
}

// function saveStudent() {
//     alert("✅ Student saved successfully! (This is a wireframe demo)");
//     closeModal();
//     renderTable();
// }

function editStudent(id) {
    const student = students.find(s => s.id === id);

    if(!student){
        alert("Student not found");
        return;
    }
    editingStudentId = id;
    document.getElementById("modalTitle").textContent = "Edit Student";

    document.getElementById("first_name").value = student.first_name;
    document.getElementById("last_name").value = student.last_name;
    document.getElementById("email").value = student.emailId;
    document.getElementById("date_of_birth").value = student.bDate;
    document.getElementById("phone").value = student.phoneNo;
    document.getElementById("address").value = student.address;
    document.getElementById("gpa").value = student.gpa;
    document.getElementById("status").value = student.status;

    document.getElementById("studentModal").classList.remove("hidden");
}

async function deleteStudent(id) {
    const isConfirmed = confirm(`Delete student #${id}?`);

    if (!isConfirmed) {
        return;
    }

    try {
        const response = await fetch(
            `http://localhost:8080/api/students/${id}`,
            {
                method: "DELETE"
            }
        );

        if (!response.ok) {
            throw new Error("Delete failed");
        }

        alert("Student deleted successfully!");

        // Reload students from backend
        getAllStudents();

    } catch (error) {
        console.error(error);
        alert("Error deleting student");
    }
}

function refreshTable() {
    alert("Table refreshed with latest data from backend");
    document.getElementById("searchInput").value = "";
    document.getElementById("statusFilter").value = "";

    getAllStudents();

}

async function searchStudents() {
    console.log("search called");
    const student = {
        first_name : document.getElementById("searchInput").value,
        status:document.getElementById("statusFilter").value
 
    }
    try {
        const response = await fetch(
            "http://localhost:8080/api/students/search",
            {
                method:"POST",
                headers:{
                    "Content-Type": "application/json"
                },
                body:JSON.stringify(student)
            }

        );

        const result = await response.json();

        if(!response.ok){
            throw new Error(result.message || "Search Failed")
        }

        students = result.data || [];
        currentPage = 1;
        renderTable();
        
    } catch (error) {
        console.error(error);
        alert("Error finding student");
        
    }
 
}


// Initialize with sample data
getAllStudents()
document.getElementById("searchInput").addEventListener("input",searchStudents);
document.getElementById("statusFilter").addEventListener("change",searchStudents);
document.getElementById("first_name").addEventListener("keypress", function(e) {
    if (!/[A-Za-z ]/.test(e.key)) {
        e.preventDefault();
    }
});
document.getElementById("last_name").addEventListener("keypress", function(e) {
    if (!/[A-Za-z ]/.test(e.key)) {
        e.preventDefault();
    }
});

const phoneInput = document.getElementById("phone");

phoneInput.addEventListener("input", function () {
    let digits = this.value.replace("+91-", "");
    digits = digits.replace(/\D/g, "");
    digits = digits.substring(0, 10);

    this.value = "+91-" + digits;
});