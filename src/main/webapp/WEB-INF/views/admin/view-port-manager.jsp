<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>View Port Manager</title>
</head>

<body>

<h1>Port Manager Details</h1>

<a href="${pageContext.request.contextPath}/admin/port-managers">
    ← Back to Port Manager Management
</a>

<br><br>

<p>
    <strong>ID:</strong>
    ${portManager.userId}
</p>

<p>
    <strong>Name:</strong>
    ${portManager.userName}
</p>

<p>
    <strong>Email:</strong>
    ${portManager.userEmail}
</p>

<p>
    <strong>Phone:</strong>
    ${portManager.userPhNo}
</p>

<p>
    <strong>Managed Port:</strong>

    <c:choose>

        <c:when test="${not empty portManager.managedPort}">
            ${portManager.managedPort.facilityName}
        </c:when>

        <c:otherwise>
            Not Assigned
        </c:otherwise>

    </c:choose>

</p>

<p>
    <strong>Status:</strong>
    ${portManager.portManagerStatus}
</p>

</body>

</html>