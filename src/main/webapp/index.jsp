<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Full Stack SignUp</title>
</head>

<body style="background-color: pink">

<form action="<%= request.getContextPath() %>/UserController" method="post">

    User Name:
    <input type="text" name="userName" required><br><br>

    User Contact No:
    <input type="number" name="userContactNo" required><br><br>

    User Address:
    <input type="text" name="userAddress" required><br><br>

    User Email ID:
    <input type="email" name="userEmailId" required><br><br>

    User Password:
    <input type="password" name="userPassword" required><br><br>

    <input type="submit" value="SignUp">

</form>

</body>
</html>
