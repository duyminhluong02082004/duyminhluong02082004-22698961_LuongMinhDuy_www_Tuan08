<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Employee List</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2 class="text-center mb-4">EMPLOYEE LIST</h2>

    <div class="d-flex justify-content-between mb-3">
        <form class="d-flex">
            <input type="text" class="form-control me-2" placeholder="Search">
            <button type="submit" class="btn btn-secondary">Search</button>
        </form>
        <a href="/" class="btn btn-primary">Add Employee</a>
    </div>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Gender</th>
            <th>Date of Birth</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="emp" items="${employees}">
            <tr>
                <td>${emp.firstName}</td>
                <td>${emp.lastName}</td>
                <td>${emp.gender}</td>
                <td>${emp.dateOfBirth}</td>
                <td>${emp.email}</td>
                <td>${emp.phoneNumber}</td>
                <td>
                    <a href="update/${emp.id}" class="text-primary">Update</a> |
                    <a href="delete/${emp.id}" class="text-danger"
                    onclick="return confirm('Are you sure you want to delete this employee?')">Delete</a>
                </td>

            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
