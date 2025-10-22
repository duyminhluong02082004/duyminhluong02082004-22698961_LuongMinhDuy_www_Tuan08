<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Registration Employee</title>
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
    </style>
</head>
<body>
<div class="container">
    <h1>REGISTRATION<br>EMPLOYEE</h1>

    <form action="register" method="post">
        <input type="text" name="firstName" placeholder="First Name" required><br>
        <input type="text" name="lastName" placeholder="Last Name" required><br>
        <input type="email" name="email" placeholder="Email" required><br>
        <input type="date" name="dateOfBirth" required><br>
        <input type="text" name="phoneNumber" placeholder="Phone number"><br>

        Gender:
        <input type="radio" name="gender" value="Male"> Male
        <input type="radio" name="gender" value="Female"> Female <br>

        <input type="text" name="address" placeholder="Address"><br>

        <div class="buttons">
            <button type="button">Back</button>
            <button type="submit">Register</button>
        </div>
    </form>
</div>
</body>
</html>
