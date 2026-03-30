package controller;

import dao.FinAssetDAO;
import dao.TikerDAO;
import domain.FinAsset;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/editfinasset")
public class EditFinAssetServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        FinAssetDAO dao = new FinAssetDAO();
        TikerDAO tikerDAO = new TikerDAO();

        int id = Integer.parseInt(request.getParameter("id"));

        request.setAttribute("assetEdit", dao.findById(id));
        request.setAttribute("assets", dao.findAll());
        request.setAttribute("tikers", tikerDAO.findAll());

        request.getRequestDispatcher("/views/editfinasset.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        FinAssetDAO dao = new FinAssetDAO();

        int id = Integer.parseInt(request.getParameter("id"));

        FinAsset f = new FinAsset(
                id,
                Integer.parseInt(request.getParameter("tikerId")),
                request.getParameter("registration"),
                request.getParameter("dataRegistration"),
                request.getParameter("emitent"),
                request.getParameter("formIssue"),
                Double.parseDouble(request.getParameter("principal")),
                Integer.parseInt(request.getParameter("amount"))
        );

        dao.update(f);

        response.sendRedirect(request.getContextPath() + "/finasset");
    }
}