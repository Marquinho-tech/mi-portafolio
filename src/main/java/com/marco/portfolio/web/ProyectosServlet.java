package com.marco.portfolio.web;

import com.marco.portfolio.model.Proyecto;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "ProyectosServlet", urlPatterns = {"/proyectos"})
public class ProyectosServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Proyecto> lista = new ArrayList<>();
        lista.add(new Proyecto("Sistema de Reservas", "API REST y SPA para reservas de hoteles.", "https://via.placeholder.com/600x300", "https://github.com/tu-usuario/reservas"));
        lista.add(new Proyecto("Chat JSP", "Chat interno con JSP/Servlets y WebSocket.", "https://via.placeholder.com/600x300", "https://github.com/tu-usuario/chat-jsp"));
        lista.add(new Proyecto("Landing Bootstrap", "Landing page responsiva con Bootstrap 5.", "https://via.placeholder.com/600x300", "https://github.com/tu-usuario/landing-bootstrap"));

        request.setAttribute("listaProyectos", lista);
        request.getRequestDispatcher("/proyectos.jsp").forward(request, response);
    }
}