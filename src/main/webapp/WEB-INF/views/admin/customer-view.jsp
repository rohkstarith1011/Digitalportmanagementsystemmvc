<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Customer Details</title>

</head>

<body>

    <h1>Customer Details</h1>

    <a href="${pageContext.request.contextPath}/admin/customers">
        ← Back to Customers
    </a>

    <br><br>

    <table border="1" cellpadding="10">

        <tr>
            <th>Customer ID</th>
            <td>${customer.userId}</td>
        </tr>

        <tr>
            <th>Name</th>
            <td>${customer.userName}</td>
        </tr>

        <tr>
            <th>Email</th>
            <td>${customer.userEmail}</td>
        </tr>

        <tr>
            <th>Phone</th>
            <td>${customer.userPhNo}</td>
        </tr>

        <tr>
            <th>GST Number</th>
            <td>${customer.gstNumber}</td>
        </tr>

        <tr>
            <th>Company Name</th>
            <td>${customer.companyName}</td>
        </tr>

    </table>

</body>

</html>