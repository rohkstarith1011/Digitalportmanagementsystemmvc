<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Edit Port Manager</title>
</head>

<body>

<h1>Edit Port Manager</h1>

<a href="${pageContext.request.contextPath}/admin/port-managers">
    ← Back to Port Manager Management
</a>

<br><br>

<c:if test="${not empty errorMessage}">
    <p>${errorMessage}</p>
</c:if>

<form action="${pageContext.request.contextPath}/admin/port-managers/update"
      method="post">

    <!-- ID must not be modified -->
    <input type="hidden"
           name="userId"
           value="${portManager.userId}">


    <label>Port Manager Name:</label>
    <br>

    <input type="text"
           name="userName"
           value="${portManager.userName}"
           required>

    <br><br>


    <label>Email:</label>
    <br>

    <input type="email"
           name="userEmail"
           value="${portManager.userEmail}"
           required>

    <br><br>


    <label>Phone Number:</label>
    <br>

    <input type="text"
           name="userPhNo"
           value="${portManager.userPhNo}"
           required>

    <br><br>


    <label>New Password:</label>
    <br>

    <input type="password"
           id="password"
           name="password"
           placeholder="Enter new password">

    <button type="button"
            id="eyeButton"
            onclick="togglePassword()">
        👁
    </button>

    <br><br>


    <label>Managed Port:</label>
    <br>

    <select name="managedPort.facilityId"
            required>

        <option value="">
            -- Select Port --
        </option>

        <c:forEach var="port"
                   items="${ports}">

            <option value="${port.facilityId}"
                <c:if test="${portManager.managedPort != null &&
                             port.facilityId == portManager.managedPort.facilityId}">
                    selected
                </c:if>>

                ${port.facilityName}

            </option>

        </c:forEach>

    </select>

    <br><br>


    <button type="submit">
        Update Port Manager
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