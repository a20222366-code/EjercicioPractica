
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<div style="padding:15px; background:#dddddd;">

    <h2>
        <%--Muestra el nombre del usuario que inició sesión. ${...} es Expression Language (EL).
            sessionScope:Busca atributos almacenados en la sesión.
            usuarioLogueado: Objeto guardado en sesión después del login.
            nombres:Propiedad del objeto usuarioLogueado.

            Equivale aproximadamente a:Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
            out.print(u.getNombres());
        --%>

        Tienda - ${sessionScope.usuarioLogueado.nombres}
    </h2>

    <%--
      Enlace a la gestión/listado de productos.
      Al hacer clic se envía una petición a ProductoServlet.--%>
    <a href="ProductoServlet">Productos</a> |
    <a href="CarritoServlet">Carrito</a> |
    <a href="LogoutServlet">Cerrar Sesión</a>

</div>


<%--Insertar el navbar en todas las vistas: <jsp:include page="/WEB-INF/navbar.jsp"/>--%>

<hr>
