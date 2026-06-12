<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Carrito</title>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<h1>Mi Carrito</h1>

<table border="1">

    <tr>
        <th>ID Item</th>
        <th>ID Producto</th>
        <th>Producto</th>
        <th>Usuario</th>
        <th>Precio Unitario</th>
        <th>Cantidad</th>
        <th>Subtotal</th>
    </tr>

    <c:forEach var="c" items="${listaCarrito}">

    <tr>
        <td>${c.idItem}</td>
        <td>${c.idProducto}</td>
        <td>${c.nombreProducto}</td>
        <td>${c.nombreUsuario}</td>
        <td>${c.precioUnit}</td>
        <td>${c.cantidad}</td>
        <td>${c.subtotal}</td>
    </tr>


    </c:forEach>
</table>





