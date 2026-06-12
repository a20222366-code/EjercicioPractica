package com.example.ejerciciopractica.Servlets;

import com.example.ejerciciopractica.Beans.Usuario;
import com.example.ejerciciopractica.Daos.UsuarioDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //Leemos datos
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password").trim();

        //Validamos los datos
        UsuarioDao usuarioDao = new UsuarioDao();
        Usuario usuario = usuarioDao.validar(email, password);

        //En caso de que exista, creamos sesión
        if (usuario != null) {
            HttpSession session = request.getSession();


            //Guardamos usuario
            session.setAttribute("usuarioLogueado", usuario);

            //Planteamos la duración de sesion en caso de estar ineactiva que seria 5 minutos
            session.setMaxInactiveInterval(300);


            //Redirigimos a PorductoServlet
            response.sendRedirect("ProductoServlet");


        }else {
            //Si falla mostramos mensaje de error y redirigimos a login
            request.setAttribute("error", "Correo o contraseña incorrectos");
            request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
        }






    }







}
