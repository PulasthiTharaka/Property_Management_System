<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Registration</title>
    <link rel="stylesheet" href="css/AdminRegistration.css">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Roboto+Condensed:wght@300&amp;display=swap" rel="stylesheet">
</head>
<body>
<%@ include file="/WEB-INF/includes/header.jspf"%>
<div class="banner-area">
    <h2 style="text-align: center;">Admin Registration</h2>
</div>

<div class="content-area">
    <c:if test="${not empty error}"><p class="message"><c:out value="${error}"/></p></c:if>
    <div class="div0" style="text-align: center;">
        <br><br>
        <img src="img/nav1.jpg" class="regimg1" alt=""><br>
        <h1 style="font-size: 40px; color: black;">DYIP RESIDENCIES</h1><br>
    </div>

    <form action="register" method="post">
        <div class="div00">
        <div class="div1">
            <div class="div2">
                <br><br><br>
                <h1 class="reg" style="text-align: center;">Registration Form</h1><br><br><br><br><br><br><br>

                <label class="name" for="name">User Name</label><br><br>
                <input type="text" name="name" id="name" class="form" placeholder="Enter Your Name" maxlength="100" required><br><br><br><br><br><br>
                <label class="name" for="email">E-mail Address</label><br><br>
                <input type="email" name="email" id="email" class="form" placeholder="name@example.com" maxlength="150" required><br><br><br><br><br><br>
                <label class="name" for="nic">NIC</label><br><br>
                <input type="text" name="nic" id="nic" class="form" placeholder="000000000V / 000000000000" pattern="[0-9]{9}[VvXx]|[0-9]{12}" title="9 digits and V/X, or 12 digits" required><br><br><br><br><br><br>
                <label class="name" for="phone">Mobile Number</label><br><br>
                <input type="text" name="phone" id="phone" class="form" placeholder="0000000000" pattern="[0-9]{10}" title="10 digits" required><br><br><br><br><br><br>
                <label class="name" for="password">Password</label><br><br>
                <input type="password" name="password" id="password" class="form" minlength="8" placeholder="At least 8 characters" required><br><br><br><br><br><br>

                <input type="submit" id="submit1" class="last" value="Register"><br><br><br><br><br><br>
            </div>
        </div>
        </div>
    </form>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf"%>
</body>
</html>
