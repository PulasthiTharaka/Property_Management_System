<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Login</title>
    <link rel="stylesheet" href="css/AdminLogin.css">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Roboto+Condensed:wght@300&amp;display=swap" rel="stylesheet">
</head>
<body>
<%@ include file="/WEB-INF/includes/header.jspf"%>
<div class="banner-area">
    <h2 style="text-align: center;">Admin Login</h2>
</div>

<div class="content-area">
    <c:if test="${param.registered eq '1'}"><p class="message">Registration complete. Please log in.</p></c:if>
    <c:if test="${not empty error}"><p class="message"><c:out value="${error}"/></p></c:if>
    <div class="contain">
        <form action="login" method="post">
            <div style="text-align: center;">
                <div class="heading">
                    <h1 style="font-size: 40px; color: black;">DYIP RESIDENCIES</h1><br><br><br>
                </div>
                <div class="up">
                    <label class="label" for="uname">User Name</label><br><br>
                    <input class="txtbox" type="text" id="uname" name="uname" placeholder="Enter User Name" required><br><br><br>

                    <label class="label" for="password">Password</label><br><br>
                    <input class="txtbox" type="password" id="password" name="password" placeholder="Enter Your Password" required><br><br><br>

                    <button class="submit" type="submit">Login</button><br><br>
                </div>
            </div>
        </form>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf"%>
</body>
</html>
