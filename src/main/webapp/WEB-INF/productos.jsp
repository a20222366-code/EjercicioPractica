<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Productos</title>
</head>
<body>

<%--Incluimos el navbar--%>
<jsp:include page="navbar.jsp"/>

<h1>Lista de Productos</h1>

<%--Boton para crear nuevos productos--%>
<br>
<a href="ProductoServlet?action=nuevo">
    <button>Nuevo Producto</button>
</a>
<br><br>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Producto</th>
        <th>Categoría</th>
        <th>Descripción</th>
        <th>Precio</th>
        <th>Stock</th>
        <th>Acción</th>
    </tr>

    <c:forEach var="p" items="${listaProductos}">
        <tr>
            <td>${p.idProducto}</td>
            <td>${p.nombreProducto}</td>
            <td>${p.nombreCategoria}</td>
            <td>${p.descripcion}</td>
            <td>${p.precio}</td>
            <td>${p.stock}</td>

                <%--Acción para añadir al carrito--%>
            <td>
                <a href="CarritoServlet?action=agregar&idProducto=${p.idProducto}">
                    <button>Añadir al carrito</button>
                </a>
            </td>


        </tr>
    </c:forEach>

</table>

</body>
</html>
