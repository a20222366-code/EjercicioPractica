package com.example.ejerciciopractica.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //Obtiene la sesión actual. En caso de que exista se la da, si no existe devuelve null
        HttpSession session = request.getSession(false);

        //Verificamos que el usuario tenga una sesión activa
        if(session != null){
            //Si la tiene invalidamos la sesión. Eliminamos los atributos almacenados y marcamos la sesión como terminada
            session.invalidate();
        }

        //Redirigimos al login
        response.sendRedirect("LoginServlet");



    }




}
