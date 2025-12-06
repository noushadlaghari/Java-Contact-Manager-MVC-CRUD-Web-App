<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Update User</title>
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
    <h1>Update User</h1>
</header>

<nav>
    <a href="<%=application.getContextPath()%>/index.jsp">Home</a>
    <a href="<%=application.getContextPath()%>/add-user.jsp">Add User</a>
    <a href="<%=application.getContextPath()%>/view-users.jsp">View Users</a>
</nav>

<div class="container">
    <form id="updateUserForm">
        <input type="hidden" name="id">
        <input type="text" name="name" placeholder="Name" maxlength="50" required>
        <div id="error-name" class="error"></div>

        <input type="email" name="email" placeholder="Email" maxlength="50" required>
        <div id="error-email" class="error"></div>

        <input type="number" name="phone" placeholder="Phone" max="20">
        <div id="error-phone" class="error"></div>

        <input type="text" name="address" placeholder="Address" maxlength="50">
        <div id="error-address" class="error"></div>


        <button type="submit">Update User</button>
    </form>

    <div id="message"></div>
</div>

<script>
    const form = document.getElementById('updateUserForm');
    const messageDiv = document.getElementById('message');
    const urlParams = new URLSearchParams(window.location.search);
    const userId = urlParams.get('id');

    async function loadUser() {
        if(!userId) return;
        try {
            const response = await fetch(`<%=application.getContextPath()%>/users?id=${userId}`);
            const result = await response.json();


            if(result.status === 'success') {
                form.id.value = result.user.id;
                form.name.value = result.user.name;
                form.email.value = result.user.email;
                form.phone.value = result.user.phone || '';
                form.address.value = result.user.address || '';
            } else {
                messageDiv.innerText = result.message;
            }
        } catch(err) {
            console.error(err);
        }
    }

    form.addEventListener('submit', async (e) => {
        e.preventDefault();

        document.getElementById('error-name').innerText = '';
        document.getElementById('error-email').innerText = '';
        messageDiv.innerText = '';

        const formData = new FormData(form);
        const data = Object.fromEntries(formData.entries());

        try {
            const response = await fetch('<%=application.getContextPath()%>/update-user', {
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
                messageDiv.innerText = result.message;
            }

        } catch(err) {
            messageDiv.innerText = 'Something went wrong!';
            console.error(err);
        }
    });

    loadUser();

</script>
</body>
</html>
