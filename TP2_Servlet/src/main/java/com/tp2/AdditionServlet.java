package com.tp2;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet("/add")
public class AdditionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	response.setContentType("text/html");
        PrintWriter out = response.getWriter();
       

        out.println("<html><body>");
        out.println("<head>");
        out.println("<title>Addition Servlet</title>");
        
        out.println("<body>");
        out.println("<form methode='POST' action='POST'>");
        
        out.println("<input type='number' name'param1'>");
        out.println("<input type='number' name'param2'>");
        out.println("<input type='submit' value'additionner'>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int val1 = 0, val2 = 0, somme = 0;
        try {
        	
            val1 = Integer.parseInt(request.getParameter("val1"));
            val2 = Integer.parseInt(request.getParameter("val2"));
            somme = val1 + val2;
        } catch (Exception e) {}

        afficherFormulaire(request, response, val1, val2, somme);
    }

    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response,
                                    int val1, int val2, int somme) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Addition Servlet</title></head><body>");
        out.println("<h2>Addition de deux nombres</h2>");
        
        if (request.getParameter("val1") != null && request.getParameter("val2") != null) {
            out.println("<p>Résultat : " + val1 + " + " + val2 + " = " + somme + "</p>");
        }

        out.println("<form action='Addition' method='POST'>");
        out.println("Nombre 1: <input type='text' name='val1'><br>");
        out.println("Nombre 2: <input type='text' name='val2'><br>");
        out.println("<input type='submit' value='Additionner'>");
        out.println("</form>");
        out.println("</body></html>");
    }
}
