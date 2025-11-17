package com.tp2;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.PrintWriter;
import java.io.IOException;


public class ContextServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext context = getServletContext();
        String webmaster = context.getInitParameter("webmaster");
        String email = context.getInitParameter("email");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Paramètres du contexte :</h2>");
        out.println("<p>Webmaster : " + webmaster + "</p>");
        out.println("<p>Email : " + email + "</p>");
        out.println("</body></html>");
    }
}
