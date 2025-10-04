<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>CD list</title>
    <link rel="stylesheet" href="css/styles.css" type="text/css">
</head>
<body>
<h2>CD list</h2>
<table border="1">
    <tr>
        <th>Description</th>
        <th>Price</th>
        <th></th>
    </tr>
    <c:forEach var="p" items="${products}">
        <tr>
            <td><c:out value="${p.description}"/></td>
            <td><fmt:formatNumber value="${p.price}" type="currency"/></td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="${p.code}">
                    <input type="hidden" name="quantity" value="1">
                    <input type="submit" name="action" value="add to cart">
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>

