<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
<head>
    <title>Your cart</title>
    <link rel="stylesheet" href="css/main.css" type="text/css">
</head>
<body>
<h2>Your cart</h2>
<table border="1">
    <tr>
        <th>Quantity</th>
        <th>Description</th>
        <th>Price</th>
        <th>Amount</th>
        <th></th>
    </tr>
    <c:forEach var="item" items="${cart.items}">
        <tr>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="${item.product.code}">
                    <input type="text" name="quantity" value="${item.quantity}" size="2">
                    <input type="submit" name="action" value="Update">
                </form>
            </td>
            <td><c:out value="${item.product.description}"/></td>
            <td><fmt:formatNumber value="${item.product.price}" type="currency"/></td>
            <td><fmt:formatNumber value="${item.total}" type="currency"/></td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="${item.product.code}">
                    <input type="submit" name="action" value="Remove">
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<br>
<a href="loadProducts">Continue Shopping</a>
</body>
</html>
