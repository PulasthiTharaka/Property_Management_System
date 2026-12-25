<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Search Properties</title>
    <link rel="stylesheet" href="css/AdminLogin.css">
    <link rel="stylesheet" href="css/SearchProperties.css">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Roboto+Condensed:wght@300&amp;display=swap" rel="stylesheet">
</head>
<body>
<%@ include file="/WEB-INF/includes/header.jspf"%>
<div class="banner-area">
    <h2 style="text-align: center;">Search Properties</h2>
</div>

<div class="content-area">
    <div class="contain">
        <form action="properties" method="get">
            <div style="text-align: center;">
                <div class="heading">
                    <h1 style="font-size: 40px; color: white;">DYIP RESIDENCIES</h1><br><br><br>
                </div>
                <div class="up">
                    <label class="label" for="type">Property Type</label><br><br>
                    <input class="txtbox" type="text" id="type" name="type" value="<c:out value='${param.type}'/>" placeholder="House, Apartment or Land" required><br><br><br>

                    <button class="submit" type="submit">SEARCH</button><br><br>
                </div>
            </div>
        </form>
    </div>

    <c:if test="${properties ne null}">
        <c:choose>
            <c:when test="${empty properties}">
                <p class="message">No properties found for that type.</p>
            </c:when>
            <c:otherwise>
                <table class="results">
                    <tr><th>ID</th><th>Type</th><th>Size</th><th>City</th><th>Near</th><th>Price (LKR)</th></tr>
                    <c:forEach var="property" items="${properties}">
                        <tr>
                            <td>${property.id}</td>
                            <td><c:out value="${property.type}"/></td>
                            <td><c:out value="${property.size}"/></td>
                            <td><c:out value="${property.city}"/></td>
                            <td><c:out value="${property.near}"/></td>
                            <td>${property.price}</td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </c:if>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf"%>
</body>
</html>
