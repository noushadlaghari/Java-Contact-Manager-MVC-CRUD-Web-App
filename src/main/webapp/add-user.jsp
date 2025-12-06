<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add User</title>
    <link rel="stylesheet" href="style.css">
    <style>
        #message{
            color:green;
            margin-block: 20px;
            font-weight: bold;
        }
    </style>
</head>
<body>
<header>
    <h1>Add User</h1>
</header>

<nav>
    <a href="<%=application.getContextPath()%>/index.jsp">Home</a>
    <a href="<%=application.getContextPath()%>/add-user.jsp">Add User</a>
    <a href="<%=application.getContextPath()%>/view-users.jsp">View Users</a>
</nav>

<div class="container">
    <form id="addUserForm">
        <input type="text" name="name" placeholder="Name" maxlength="50" required>
        <div id="error-name" class="error"></div>

        <input type="email" name="email" placeholder="Email" maxlength="50" required>
        <div id="error-email" class="error"></div>

        <input type="number" name="phone" placeholder="Phone" maxlength="20">
        <div id="error-phone" class="error"></div>


        <input type="text" name="address" placeholder="Address" maxlength="50">
        <div id="error-address" class="error"></div>


        <button type="submit">Add User</button>
    </form>

    <div id="message"></div>
</div>

<script>
    const form = document.getElementById('addUserForm');
    const messageDiv = document.getElementById('message');

    form.addEventListener('submit', async (e) => {
        e.preventDefault();

        // Clear previous errors
        document.getElementById('error-name').innerText = '';
        document.getElementById('error-email').innerText = '';
        messageDiv.innerText = '';

        const formData = new FormData(form);
        const data = Object.fromEntries(formData.entries());

        try {
            const response = await fetch('<%=application.getContextPath()%>/users', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: new URLSearchParams(data)
            });

            const result = await response.json();

            if(result.status === 'error') {
                if(result.name) document.getElementById('error-name').innerText = result.name;
                if(result.email) document.getElementById('error-email').innerText = result.email;
                if(result.phone) document.getElementById('error-phone').innerText = result.phone;
                if(result.address) document.getElementById('error-address').innerText = result.address;
            } else if(result.status === 'success') {
                messageDiv.innerText = 'User added successfully!';
                form.reset();
            }

        } catch (err) {
            messageDiv.innerText = 'Something went wrong!';
            console.error(err);
        }
    });

</script>
</body>
</html>
