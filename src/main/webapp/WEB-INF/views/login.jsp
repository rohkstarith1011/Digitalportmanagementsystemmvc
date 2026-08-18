<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Digital Port Management System - Login</title>
</head>

<body>

<h1>Digital Port Management System</h1>

<h2>Login</h2>

<form action="${pageContext.request.contextPath}/login"
      method="post">
<label>Email:</label>
    <input type="email"
           name="email"
           required>

    
    <br>
	<label>Password:</label>
    <input type="password"
           id="password"
           name="password"
           required>

    <button type="button"
            id="eyeButton"
            onclick="togglePassword()">
        👁
    </button>
	<br>
    <select name="role" required>

        <option value="ADMIN">Admin</option>
        <option value="PORT_MANAGER">Port Manager</option>
        <option value="YARD_OPERATOR">Yard Operator</option>
        <option value="CUSTOMS_OFFICER">Customs Officer</option>
        <option value="CUSTOMER">Customer</option>

    </select>
	<br>
    <button type="submit">
        Login
    </button>

</form>
<script>

function togglePassword() {

    const passwordField =
        document.getElementById("password");

    const eyeButton =
        document.getElementById("eyeButton");

    if (passwordField.type === "password") {

        passwordField.type = "text";
        eyeButton.textContent = "🙈";

    } else {

        passwordField.type = "password";
        eyeButton.textContent = "👁";

    }
}

</script>
</body>

</html>