package com.tp2;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.PrintWriter;
import java.io.IOException;

@WebServlet("/SimpleServlet")
public class SimpleServlet implements Servlet {
    private ServletConfig config;

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.config = config;
    }

    @Override
    public void service(ServletRequest request, ServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Bonjour, ceci est une servlet simple !</h2>");
        out.println("</body></html>");
    }

    @Override
    public void destroy() {}

    @Override
    public ServletConfig getServletConfig() { return config; }

    @Override
    public String getServletInfo() { return "SimpleServlet"; }
}
