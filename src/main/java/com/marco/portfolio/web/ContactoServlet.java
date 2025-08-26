package com.marco.portfolio.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ContactoServlet", urlPatterns = {"/enviarMensaje"})
public class ContactoServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String mensaje = request.getParameter("mensaje");

        // Aquí podrías guardar en DB o enviar un correo.
        System.out.printf("Mensaje de contacto: %s <%s> -> %s%n", nombre, correo, mensaje);

        request.setAttribute("status", "ok");
        request.getRequestDispatcher("/contacto.jsp").forward(request, response);
    }
}