package controller;

import dao.SecurityDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/deletesecurity")
public class DeleteSecurityServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        SecurityDAO dao = new SecurityDAO();
        int id = Integer.parseInt(request.getParameter("id"));

        dao.delete(id);

        response.sendRedirect(request.getContextPath() + "/security");
    }
}