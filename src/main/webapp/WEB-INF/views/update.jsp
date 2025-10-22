<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Update Employee</title>
    <style>
        body {
            font-family: Arial;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .container {
            width: 400px;
            border: 1px solid #ccc;
            padding: 20px;
            border-radius: 10px;
        }
        h1 {
            text-align: center;
        }
        input, select {
            width: 100%;
            padding: 6px;
            margin: 5px 0;
        }
        .buttons {
            display: flex;
            justify-content: space-between;
        }
        .error {
            color: red;
            font-size: 12px;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>UPDATE EMPLOYEE</h1>

    <form:form action="${pageContext.request.contextPath}/update/${employee.id}" method="post" modelAttribute="employee">
        <form:input path="firstName" placeholder="First Name"/>
        <form:errors path="firstName" cssClass="error"/>

        <form:input path="lastName" placeholder="Last Name"/>
        <form:errors path="lastName" cssClass="error"/>

        <form:input path="email" placeholder="Email"/>
        <form:errors path="email" cssClass="error"/>

        <form:input path="dateOfBirth" type="date"/>
        <form:errors path="dateOfBirth" cssClass="error"/>

        <form:input path="phoneNumber" placeholder="Phone number"/>
        <form:errors path="phoneNumber" cssClass="error"/>

        Gender:
        <form:radiobutton path="gender" value="Male"/> Male
        <form:radiobutton path="gender" value="Female"/> Female
        <form:errors path="gender" cssClass="error"/>

        <form:input path="address" placeholder="Address"/>
        <form:errors path="address" cssClass="error"/>

        <div class="buttons">
            <a href="${pageContext.request.contextPath}/list">Back</a>
            <button type="submit">Update</button>
        </div>
    </form:form>
</div>
</body>
</html>
