<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>
    <meta charset="UTF-8">
    <title>View Yard Operator</title>
</head>

<body>

<h1>Yard Operator Details</h1>

<a href="${pageContext.request.contextPath}/admin/yard-operators">
    ← Back to Yard Operator Management
</a>

<br><br>


<p>
    <strong>ID:</strong>
    ${yardOperator.userId}
</p>


<p>
    <strong>Name:</strong>
    ${yardOperator.userName}
</p>


<p>
    <strong>Email:</strong>
    ${yardOperator.userEmail}
</p>


<p>
    <strong>Phone:</strong>
    ${yardOperator.userPhNo}
</p>


<p>
    <strong>Equipment Type:</strong>
    ${yardOperator.equipmentType}
</p>


<p>

    <strong>Assigned Yard:</strong>

    <c:choose>

        <c:when test="${not empty yardOperator.assignedYard}">

            ${yardOperator.assignedYard.facilityName}

        </c:when>

        <c:otherwise>

            Not Assigned

        </c:otherwise>

    </c:choose>

</p>


<p>
    <strong>Status:</strong>
    ${yardOperator.yardOperatorStatus}
</p>

</body>

</html>