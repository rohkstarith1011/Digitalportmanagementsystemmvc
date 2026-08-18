<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Customer Management</title>

</head>

<body>

    <h1>Customer Management</h1>

    <a href="${pageContext.request.contextPath}/admin/dashboard">
        ← Back to Dashboard
    </a>
	<br><br>

	<a href="${pageContext.request.contextPath}/admin/customers/add">
	    + Add Customer
	</a>
	
	
<br><br>
    <br><br>

    <h2>All Customers</h2>

    <table border="1" cellpadding="8">

        <thead>

            <tr>

                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>GST Number</th>
                <th>Company</th>
                <th>Action</th>

            </tr>

        </thead>

        <tbody>

            <c:forEach var="customer"
                       items="${customers}">

                <tr>

                    <td>${customer.userId}</td>

                    <td>${customer.userName}</td>

                    <td>${customer.userEmail}</td>

                    <td>${customer.userPhNo}</td>

                    <td>${customer.gstNumber}</td>

                    <td>${customer.companyName}</td>

                   <td>

    <a href="${pageContext.request.contextPath}/admin/customers/view?id=${customer.userId}">
        View
    </a>

    |

    <form action="${pageContext.request.contextPath}/admin/customers/delete"
          method="post"
          style="display:inline;">

        <input type="hidden"
               name="id"
               value="${customer.userId}">

        <button type="submit"
                onclick="return confirm('Are you sure you want to delete this customer?');">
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