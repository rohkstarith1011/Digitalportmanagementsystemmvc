<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>
    <meta charset="UTF-8">
    <title>Manage Yard Operators</title>
</head>

<body>

<h1>Manage Yard Operators</h1>

<a href="${pageContext.request.contextPath}/admin/dashboard">
    ← Back to Dashboard
</a>

<br><br>

<a href="${pageContext.request.contextPath}/admin/yard-operators/add">
    Add Yard Operator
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
            <th>Equipment Type</th>
            <th>Assigned Yard</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>

    </thead>


    <tbody>

        <c:forEach var="yardOperator"
                   items="${yardOperators}">

            <tr>

                <td>
                    ${yardOperator.userId}
                </td>

                <td>
                    ${yardOperator.userName}
                </td>

                <td>
                    ${yardOperator.userEmail}
                </td>

                <td>
                    ${yardOperator.userPhNo}
                </td>

                <td>
                    ${yardOperator.equipmentType}
                </td>

                <td>

                    <c:choose>

                        <c:when test="${not empty yardOperator.assignedYard}">
                            ${yardOperator.assignedYard.facilityName}
                        </c:when>

                        <c:otherwise>
                            Not Assigned
                        </c:otherwise>

                    </c:choose>

                </td>

                <td>
                    ${yardOperator.yardOperatorStatus}
                </td>

                <td>

                    <a href="${pageContext.request.contextPath}/admin/yard-operators/view?id=${yardOperator.userId}">
                        View
                    </a>

                    |

                    <a href="${pageContext.request.contextPath}/admin/yard-operators/edit?id=${yardOperator.userId}">
                        Edit
                    </a>

                    |

                    <a href="${pageContext.request.contextPath}/admin/yard-operators/reassign?id=${yardOperator.userId}">
                        Reassign Yard
                    </a>

                    |

                    <form action="${pageContext.request.contextPath}/admin/yard-operators/delete"
                          method="post"
                          style="display:inline;">

                        <input type="hidden"
                               name="id"
                               value="${yardOperator.userId}">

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