package com.tp1;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;  
import java.util.Map;     

@WebServlet("/InfoServlet")
public class InfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Informations du client :</h2>");

        out.println("<p>Type mime de la requête : " + request.getContentType() + "</p>");
        out.println("<p>Protocole de la requête : " + request.getProtocol() + "</p>");
        out.println("<p>Adresse IP du client : " + request.getRemoteAddr() + "</p>");
        out.println("<p>Nom du client : " + request.getRemoteHost() + "</p>");
        out.println("<p>Nom du serveur qui a reçu la requête : " + request.getServerName() + "</p>");
        out.println("<p>Port du serveur qui a reçu la requête : " + request.getServerPort() + "</p>");
        out.println("<p>Scheme : " + request.getScheme() + "</p>");

        out.println("<h3>Liste des paramètres :</h3>");
        Map<String, String[]> params = request.getParameterMap();
        if (params.isEmpty()) {
            out.println("<p>Aucun paramètre</p>");
        } else {
            out.println("<ul>");
            for (String key : params.keySet()) {
                for (String value : params.get(key)) {
                    out.println("<li>nom : " + key + " valeur : " + value + "</li>");
                }
            }
            out.println("</ul>");
        }

        out.println("</body></html>");
    }
}
