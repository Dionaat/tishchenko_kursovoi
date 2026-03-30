package controller;

import dao.FinAssetDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/deletefinasset")
public class DeleteFinAssetServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        FinAssetDAO dao = new FinAssetDAO();
        int id = Integer.parseInt(request.getParameter("id"));

        dao.delete(id);

        response.sendRedirect(request.getContextPath() + "/finasset");
    }
}