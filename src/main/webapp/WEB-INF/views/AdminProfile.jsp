<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Profile</title>
    <link rel="stylesheet" href="css/AdminProfile.css">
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
    <table style="background-color: black; width: 100%; height: 50px;"></table>

    <div class="div1">
        <div class="div2">
            <br><br><br>
            <h1 class="reg1">Your Profile</h1><br><br><br><br><br>
            <img class="logo2" src="img/oop13.png" alt=""><br><br><br><br><br><br><br><br><br><br><br>

                <label class="name" for="id">Admin ID:</label>
                <input type="text" name="id" id="id" class="form" value="<c:out value='${admin.id}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="name">Name:</label>
                <input type="text" name="name" id="name" class="form" value="<c:out value='${admin.name}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="email">E-mail Address:</label>
                <input type="email" name="email" id="email" class="form" value="<c:out value='${admin.email}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="nic">NIC:</label>
                <input type="text" name="nic" id="nic" class="form" value="<c:out value='${admin.nic}'/>" readonly><br><br><br><br><br><br>
                <label class="name" for="phone">Mobile Number:</label>
                <input type="text" name="phone" id="phone" class="form" value="<c:out value='${admin.phone}'/>" readonly><br><br><br><br><br><br>
        </div>
    </div>

    <a href="update"><input type="button" class="last1" value="Update"></a>
    <br><br><br>
    <a href="delete"><input type="button" class="last2" value="Delete Account"></a>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf"%>
</body>
</html>
