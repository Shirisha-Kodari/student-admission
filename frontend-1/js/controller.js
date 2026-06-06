const students = [];

function submitApplication() {

    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const phone = document.getElementById("phone").value;
    const city = document.getElementById("city").value;
    const address = document.getElementById("address").value;

    if (!name || !email || !phone) {
        alert("Please fill all required fields");
        return;
    }

    const student = {
        name,
        email,
        phone,
        address: city + " - " + address,
        registeredAt: new Date().toLocaleString()
    };

    students.push(student);

    alert("Admission Applied Successfully!");

    resetForm();
}

function resetForm() {
    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("phone").value = "";
    document.getElementById("city").value = "";
    document.getElementById("address").value = "";
}

function loadStudents() {

    const tbody = document.getElementById("student-tbody");

    if (students.length === 0) {
        tbody.innerHTML = `
            <tr>
                <td colspan="6">No Students Registered</td>
            </tr>
        `;
        return;
    }

    tbody.innerHTML = "";

    students.forEach((student, index) => {

        tbody.innerHTML += `
        <tr>
            <td>${index + 1}</td>
            <td>${student.name}</td>
            <td>${student.email}</td>
            <td>${student.phone}</td>
            <td>${student.address}</td>
            <td>${student.registeredAt}</td>
        </tr>
        `;
    });
}