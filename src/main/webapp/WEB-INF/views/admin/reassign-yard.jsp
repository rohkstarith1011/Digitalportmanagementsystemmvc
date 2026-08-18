<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Reassign Yard</title>

</head>

<body>

<h1>Reassign Yard</h1>


<a href="${pageContext.request.contextPath}/admin/yard-operators">
    ← Back to Yard Operator Management
</a>

<br><br>


<c:if test="${not empty errorMessage}">

    <p>
        ${errorMessage}
    </p>

</c:if>


<p>

    <strong>Yard Operator ID:</strong>

    ${yardOperator.userId}

</p>


<p>

    <strong>Yard Operator Name:</strong>

    ${yardOperator.userName}

</p>


<p>

    <strong>Current Yard:</strong>

    <c:choose>

        <c:when test="${not empty yardOperator.assignedYard}">

            ${yardOperator.assignedYard.facilityName}

        </c:when>

        <c:otherwise>

            Not Assigned

        </c:otherwise>

    </c:choose>

</p>


<form action="${pageContext.request.contextPath}/admin/yard-operators/reassign"
      method="post">


    <input type="hidden"
           name="yardOperatorId"
           value="${yardOperator.userId}">


    <label>
        Select New Yard:
    </label>

    <br>


    <select name="newYardId"
            required>

        <option value="">
            -- Select New Yard --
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
        Reassign Yard
    </button>

</form>

</body>

</html>