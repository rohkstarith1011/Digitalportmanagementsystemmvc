<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Add Yard Operator</title>

</head>

<body>

<h1>Add Yard Operator</h1>

<a href="${pageContext.request.contextPath}/admin/yard-operators">
    ← Back to Yard Operator Management
</a>

<br><br>

<c:if test="${not empty errorMessage}">

    <p>
        ${errorMessage}
    </p>

</c:if>


<form action="${pageContext.request.contextPath}/admin/yard-operators"
      method="post">


    <label>Yard Operator Name:</label>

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


    <!-- EQUIPMENT TYPE -->

    <label>Equipment Type:</label>

    <br>

    <select name="equipmentType"
            required>

        <option value="">
            -- Select Equipment Type --
        </option>

        <option value="CRANE">
            CRANE
        </option>

        <option value="FORKLIFT">
            FORKLIFT
        </option>

        <option value="TRUCK">
            TRUCK
        </option>

        <option value="OTHER">
            OTHER
        </option>

    </select>

    <br><br>


    <!-- YARD -->

    <label>Assigned Yard:</label>

    <br>

    <select name="assignedYard.facilityId"
            required>

        <option value="">
            -- Select Yard --
        </option>

        <c:forEach var="yard"
                   items="${yards}">

            <option value="${yard.facilityId}">

                ${yard.facilityName}

            </option>

        </c:forEach>

    </select>

    <br><br>


    <button type="submit">
        Add Yard Operator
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