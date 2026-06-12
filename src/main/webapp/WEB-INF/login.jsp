<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h1>Iniciar Sesión</h1>

<%
    //Obtiene el atributo "error" enviado desde el Servlet -> request.getAttribute() devuelve un Object, por eso se convierte (cast) a String.
    String error = (String) request.getAttribute("error");
    // Verifica si existe un mensaje de error
    if(error != null){
%>

<%--Si existe un error, se muestra en color rojo. <%= error %> imprime el valor de la variable en el HTML--%>
<p style="color:red;"><%= error %></p>

<%
    }
%>

<%--Cuando el usuario presione "Ingresar", los datos serán enviados al Servlet llamado LoginServlet.--%>
<form action="LoginServlet" method="post">

    <label>Email:</label>
    <input type="email" name="email" required>
    <br><br>

    <label>Password:</label>
    <input type="password" name="password" required>
    <br><br>

    <%-- Botón para enviar el formulario--%>
    <button type="submit">Ingresar</button>

</form>

</body>
</html>
