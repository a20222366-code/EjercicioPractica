package com.example.ejerciciopractica.Servlets;

import com.example.ejerciciopractica.DTOs.ProductoDto;
import com.example.ejerciciopractica.Daos.ProductoDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        //Evitamos que entren sin login (seguridad)
        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("usuarioLogueado") == null){
            response.sendRedirect("LoginServlet");
            return;
        }

        //Leemos la accion
        String action = request.getParameter("action");

        //En caso de que no se ingrese una accion, listamos por defecto
        if (action == null) {
            action = "listar";
        }

        switch (action) {

            case "listar":
                //Llamamos al Dao
                ProductoDao productoDao = new ProductoDao();
                ArrayList<ProductoDto> listaProductos = productoDao.listarProductos();

                //Enviamos la lista al jsp
                request.setAttribute("listaProductos", listaProductos);
                request.getRequestDispatcher("/WEB-INF/productos.jsp").forward(request, response);


                break;


            case "nuevo":
                //Nos dirigimos al form
                request.getRequestDispatcher("/WEB-INF/nuevoProducto.jsp").forward(request, response);
                break;




        }








    }



    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        //Leemos datos
        int idCategoria = Integer.parseInt(request.getParameter("idCategoria"));
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        //Llamamos al DAO
        ProductoDao productoDao = new ProductoDao();

        productoDao.insertarProducto(idCategoria, nombre, descripcion, precio, stock);

        response.sendRedirect("ProductoServlet");






    }






}
