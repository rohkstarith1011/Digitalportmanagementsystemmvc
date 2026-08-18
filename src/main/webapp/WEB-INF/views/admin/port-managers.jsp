<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Port Managers</title>
</head>

<body>

<h1>Manage Port Managers</h1>

<a href="${pageContext.request.contextPath}/admin/dashboard">
    ← Back to Dashboard
</a>

<br><br>

<a href="${pageContext.request.contextPath}/admin/port-managers/add">
    Add Port Manager
</a>

<br><br>

<c:if test="${not empty errorMessage}">
    <p>${errorMessage}</p>
</c:if>

<table border="1">

    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Managed Port</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>
    </thead>

    <tbody>

        <c:forEach var="portManager"
                   items="${portManagers}">

            <tr>

                <td>${portManager.userId}</td>

                <td>${portManager.userName}</td>

                <td>${portManager.userEmail}</td>

                <td>${portManager.userPhNo}</td>

                <td>
                    <c:choose>

                        <c:when test="${not empty portManager.managedPort}">
                            ${portManager.managedPort.facilityName}
                        </c:when>

                        <c:otherwise>
                            Not Assigned
                        </c:otherwise>

                    </c:choose>
                </td>

                <td>
                    ${portManager.portManagerStatus}
                </td>

                <td>

                    <a href="${pageContext.request.contextPath}/admin/port-managers/view?id=${portManager.userId}">
                        View
                    </a>

                    |

                    <a href="${pageContext.request.contextPath}/admin/port-managers/edit?id=${portManager.userId}">
                        Edit
                    </a>

                    |
					|
					<a href="${pageContext.request.contextPath}/admin/port-managers/reassign?id=${portManager.userId}">
					    Reassign Port
					</a>
|
                    <form action="${pageContext.request.contextPath}/admin/port-managers/delete"
                          method="post"
                          style="display:inline;">

                        <input type="hidden"
                               name="id"
                               value="${portManager.userId}">

                        <button type="submit">
                            Delete
                        </button>

                    </form>

                </td>

            </tr>

        </c:forEach>

    </tbody>

</table>

</body>
</html>