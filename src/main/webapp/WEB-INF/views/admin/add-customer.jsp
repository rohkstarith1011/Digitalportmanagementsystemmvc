<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Customer</title>
</head>

<body>

<h1>Add Customer</h1>

<a href="${pageContext.request.contextPath}/admin/customers">
    ← Back to Customer Management
</a>

<br><br>
<c:if test="${not empty errorMessage}">
    <div class="error-message">
        ${errorMessage}
    </div>
</c:if>
<form action="${pageContext.request.contextPath}/admin/customers"
      method="post">

    <label>Customer Name:</label>
    <br>
    <input type="text"
           name="userName"
           required>

    <br><br>

    <label>Email:</label>
    <br>
    <input type="email"
           name="userEmail"
           required>

    <br><br>

    <label>Phone Number:</label>
    <br>
    <input type="text"
           name="userPhNo"
           required>

    <br><br>

    <label>Password:</label>
<br>

<input type="password"
       id="password"
       name="password"
       required>

<button type="button"
        id="eyeButton"
        onclick="togglePassword()">
    👁
</button>
    <br><br>

    <label>GST Number:</label>
    <br>
    <input type="text"
           name="gstNumber"
           required>

    <br><br>

    <label>Company Name:</label>
    <br>
    <input type="text"
           name="companyName"
           required>

    <br><br>

    <button type="submit">
        Create Customer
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