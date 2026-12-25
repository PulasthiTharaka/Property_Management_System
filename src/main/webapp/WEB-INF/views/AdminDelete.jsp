<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Delete Profile</title>
    <link rel="stylesheet" href="css/AdminForm.css">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Roboto+Condensed:wght@300&amp;display=swap" rel="stylesheet">
</head>
<body>
<%@ include file="/WEB-INF/includes/header.jspf"%>
<div class="banner-area">
    <br><br><br><br>
    <img src="img/nav1.jpg" class="regimg1" alt="">
    <h2 style="text-align: center; color: white;">DYIP Residencies PVC</h2><br>
</div>

<div class="content-area">
    <c:if test="${not empty error}"><p class="message"><c:out value="${error}"/></p></c:if>
    <img src="img/oop7.jpg" class="regimg2" alt="">

    <form action="delete" method="post">
        <div class="div00">
        <div class="div1">
            <div class="div2">
                <br><br><br>
                <h1 class="reg1">Delete Your Profile</h1><br><br><br><br><br>

                <label class="name" for="id">Admin ID:</label><br><br>
                <input type="text" name="id" id="id" class="form" value="<c:out value='${admin.id}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="name">Name:</label><br><br>
                <input type="text" name="name" id="name" class="form" value="<c:out value='${admin.name}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="email">E-mail Address:</label><br><br>
                <input type="email" name="email" id="email" class="form" value="<c:out value='${admin.email}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="nic">NIC:</label><br><br>
                <input type="text" name="nic" id="nic" class="form" value="<c:out value='${admin.nic}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="phone">Mobile Number:</label><br><br>
                <input type="text" name="phone" id="phone" class="form" value="<c:out value='${admin.phone}'/>" readonly><br><br><br><br><br><br>

                <input type="submit" id="submit1" class="last" value="Delete"><br><br><br><br><br><br>
            </div>
        </div>
        </div>
    </form>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf"%>
</body>
</html>
