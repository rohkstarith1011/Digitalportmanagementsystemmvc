<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Admin Dashboard</title>

</head>

<body>

    <h1>Digital Port Cargo Management System</h1>

    <h2>Admin Dashboard</h2>

    <p>Welcome, Administrator.</p>


    <h3>Admin Menu</h3>

    <ul>

        <!-- 1. Manage Customers -->
        <li>
            <a href="${pageContext.request.contextPath}/admin/customers">
                Manage Customers
            </a>
        </li>


        <!-- 2. Manage Port Managers -->
        <li>
            <a href="${pageContext.request.contextPath}/admin/port-managers">
                Manage Port Managers
            </a>
        </li>


        <!-- 3. Manage Yard Operators -->
        <li>
		    <a href="${pageContext.request.contextPath}/admin/yard-operators">
		        Manage Yard Operators
		    </a>
		</li>


        <!-- 4. Manage Customs Officers -->
        <li>
            <a href="${pageContext.request.contextPath}/admin/customs-officers">
                Manage Customs Officers
            </a>
        </li>


        <!-- 5. View Analytics -->
        <li>
            <a href="${pageContext.request.contextPath}/admin/analytics">
                View Analytics
            </a>
        </li>


        <!-- 6. View Dashboard -->
        <li>
            <a href="${pageContext.request.contextPath}/admin/dashboard">
                View Dashboard
            </a>
        </li>

    </ul>


    <br>

    <!-- 7. Logout -->
    <form action="${pageContext.request.contextPath}/logout"
          method="post">

        <button type="submit">
            Logout
        </button>

    </form>

</body>

</html>