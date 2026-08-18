<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Edit Yard Operator</title>

</head>

<body>

<h1>Edit Yard Operator</h1>

<a href="${pageContext.request.contextPath}/admin/yard-operators">
    ← Back to Yard Operator Management
</a>

<br><br>


<c:if test="${not empty errorMessage}">

    <p>
        ${errorMessage}
    </p>

</c:if>


<form action="${pageContext.request.contextPath}/admin/yard-operators/update"
      method="post">


    <input type="hidden"
           name="userId"
           value="${yardOperator.userId}">


    <label>Yard Operator Name:</label>

    <br>

    <input type="text"
           name="userName"
           value="${yardOperator.userName}"
           required>

    <br><br>


    <label>Email:</label>

    <br>

    <input type="email"
           name="userEmail"
           value="${yardOperator.userEmail}"
           required>

    <br><br>


    <label>Phone Number:</label>

    <br>

    <input type="text"
           name="userPhNo"
           value="${yardOperator.userPhNo}"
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


    <label>Equipment Type:</label>

    <br>

    <select name="equipmentType"
            required>

        <option value="">
            -- Select Equipment Type --
        </option>

        <option value="CRANE"
            <c:if test="${yardOperator.equipmentType == 'CRANE'}">
                selected
            </c:if>>
            CRANE
        </option>

        <option value="FORKLIFT"
            <c:if test="${yardOperator.equipmentType == 'FORKLIFT'}">
                selected
            </c:if>>
            FORKLIFT
        </option>

        <option value="TRUCK"
            <c:if test="${yardOperator.equipmentType == 'TRUCK'}">
                selected
            </c:if>>
            TRUCK
        </option>

        <option value="OTHER"
            <c:if test="${yardOperator.equipmentType == 'OTHER'}">
                selected
            </c:if>>
            OTHER
        </option>

    </select>

    <br><br>


    <label>Assigned Yard:</label>

    <br>

    <select name="assignedYard.facilityId"
            required>

        <option value="">
            -- Select Yard --
        </option>

        <c:forEach var="yard"
                   items="${yards}">

            <option value="${yard.facilityId}"

                <c:if test="${yardOperator.assignedYard != null &&
                             yard.facilityId == yardOperator.assignedYard.facilityId}">
                    selected
                </c:if>>

                ${yard.facilityName}

            </option>

        </c:forEach>

    </select>

    <br><br>


    <button type="submit">
        Update Yard Operator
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