<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>View Users</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<header>
    <h1>View Users</h1>
</header>

<nav>
    <a href="<%=application.getContextPath()%>/index.jsp">Home</a>
    <a href="<%=application.getContextPath()%>/add-user.jsp">Add User</a>
    <a href="<%=application.getContextPath()%>/view-users.jsp">View Users</a>
</nav>

<div class="container">
    <table id="usersTable">
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Address</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody></tbody>
    </table>
</div>

<script>

    const tableBody = document.querySelector('#usersTable tbody');

    async function fetchUsers() {
        tableBody.innerHTML = '';
        try {
            const response = await fetch('<%=application.getContextPath()%>/users');
            const result = await response.json();

            if(result.status === 'success') {
                result.users.forEach(user => {
                    const tr = document.createElement('tr');
                    tr.innerHTML = `
                    <td>${user.id}</td>
                    <td>${user.name}</td>
                    <td>${user.email}</td>
                    <td>${user.phone || ''}</td>
                    <td>${user.address || ''}</td>
                    <td>
                        <button onclick="editUser(${user.id})">Edit</button>
                        <button onclick="deleteUser(${user.id})">Delete</button>
                    </td>
                `;
                    tableBody.appendChild(tr);
                });
            }

        } catch (err) {
            console.error(err);
        }
    }

    async function deleteUser(id) {
        if(!confirm('Are you sure you want to delete this user?')) return;

        try {
            const response = await fetch(`<%=application.getContextPath()%>/users?id=${id}`, { method: 'DELETE' });
            const result = await response.json();
            alert(result.message);
            fetchUsers();
        } catch (err) {
            console.error(err);
        }
    }

    function editUser(id) {
        window.location.href = `<%=application.getContextPath()%>/update-user.jsp?id=${id}`;
    }

    fetchUsers();


</script>
</body>
</html>
