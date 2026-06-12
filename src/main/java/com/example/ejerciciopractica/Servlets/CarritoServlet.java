package com.example.ejerciciopractica.Servlets;

import com.example.ejerciciopractica.Beans.Usuario;
import com.example.ejerciciopractica.DTOs.CarritoDto;
import com.example.ejerciciopractica.Daos.CarritoDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/CarritoServlet")
public class CarritoServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        //Protegemos que solo puedan ingresar los usuarios que se haya logueado
        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("usuarioLogueado") == null){
            response.sendRedirect("LoginServlet");
            return;
        }

        //Obtenemos usuario
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        //Leemos la acción
        String action = request.getParameter("action");

        if(action == null){
            action = "listar";
        }

        CarritoDao carritoDao = new CarritoDao();

        switch(action){
            case "agregar":

                int idProducto = Integer.parseInt(request.getParameter("idProducto"));

                carritoDao.agregarProducto(usuario.getIdUsuario(), idProducto);

                response.sendRedirect("ProductoServlet");
                break;

            case "listar":

                ArrayList<CarritoDto> listaCarrito =
                        carritoDao.listarCarrito(usuario.getIdUsuario());

                request.setAttribute("listaCarrito", listaCarrito);

                request.getRequestDispatcher("/WEB-INF/carrito.jsp")
                        .forward(request, response);

                break;


        }

    }








}
