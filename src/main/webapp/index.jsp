<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home - User Management</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<header>
    <h1>User Management System</h1>
</header>

<nav>
    <a href="<%=application.getContextPath()%>/index.jsp">Home</a>
    <a href="<%=application.getContextPath()%>/add-user.jsp">Add User</a>
    <a href="<%=application.getContextPath()%>/view-users.jsp">View Users</a>
</nav>

<div class="container">
    <h2>Welcome to User Management System</h2>
    <p>Use the navigation above to manage users.</p>
</div>
</body>
</html>
