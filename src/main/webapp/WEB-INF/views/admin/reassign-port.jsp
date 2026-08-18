<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Reassign Port</title>

</head>

<body>

<h1>Reassign Port</h1>

<a href="${pageContext.request.contextPath}/admin/port-managers">
    ← Back to Port Manager Management
</a>

<br><br>

<c:if test="${not empty errorMessage}">

    <p>
        ${errorMessage}
    </p>

</c:if>


<p>
    <strong>Port Manager ID:</strong>
    ${portManager.userId}
</p>


<p>
    <strong>Port Manager Name:</strong>
    ${portManager.userName}
</p>


<p>
    <strong>Current Port:</strong>

    <c:choose>

        <c:when test="${not empty portManager.managedPort}">

            ${portManager.managedPort.facilityName}

        </c:when>

        <c:otherwise>

            Not Assigned

        </c:otherwise>

    </c:choose>

</p>


<form action="${pageContext.request.contextPath}/admin/port-managers/reassign"
      method="post">

    <input type="hidden"
           name="portManagerId"
           value="${portManager.userId}">


    <label>
        Select New Port:
    </label>

    <br>

    <select name="newPortId"
            required>

        <option value="">
            -- Select New Port --
        </option>


        <c:forEach var="port"
                   items="${ports}">

            <option value="${port.facilityId}">

                ${port.facilityName}

            </option>

        </c:forEach>

    </select>


    <br><br>


    <button type="submit">
        Reassign Port
    </button>

</form>

</body>

</html>