<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Customer</title>
</head>

<body>

<h1>Edit Customer</h1>

<a href="${pageContext.request.contextPath}/admin/customers">
    ← Back to Customer Management
</a>

<br><br>

<c:if test="${not empty errorMessage}">
    <div class="error-message">
        ${errorMessage}
    </div>
</c:if>

<form action="${pageContext.request.contextPath}/admin/customers/update"
      method="post">

    <!-- Customer ID is not editable -->
    <input type="hidden"
           name="userId"
           value="${customer.userId}">

    <label>Customer Name:</label>
    <br>
    <input type="text"
           name="userName"
           value="${customer.userName}"
           required>

    <br><br>

    <label>Email:</label>
    <br>
    <input type="email"
           name="userEmail"
           value="${customer.userEmail}"
           required>

    <br><br>

    <label>Phone Number:</label>
    <br>
    <input type="text"
           name="userPhNo"
           value="${customer.userPhNo}"
           required>

    <br><br>

    <label>Password:</label>
    <br>
    <input type="password"
       id="password"
       name="password"
       placeholder="Enter new password"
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
           value="${customer.gstNumber}"
           required>

    <br><br>

    <label>Company Name:</label>
    <br>
    <input type="text"
           name="companyName"
           value="${customer.companyName}"
           required>

    <br><br>

    <button type="submit">
        Update Customer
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