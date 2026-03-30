package controller;

import dao.SecurityDAO;
import dao.FinAssetDAO;
import domain.Security;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/security")
public class SecurityServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        SecurityDAO dao = new SecurityDAO();
        FinAssetDAO faDao = new FinAssetDAO();

        request.setAttribute("securities", dao.findAll());
        request.setAttribute("assets", faDao.findAll());

        request.getRequestDispatcher("/views/security.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        SecurityDAO dao = new SecurityDAO();

        dao.insert(new Security(
                Integer.parseInt(request.getParameter("finAssetId")),
                request.getParameter("dateAccommodation"),
                request.getParameter("dateReport")
        ));

        response.sendRedirect(request.getContextPath() + "/security");
    }
}