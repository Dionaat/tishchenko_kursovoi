package controller;

import dao.FinAssetDAO;
import dao.TikerDAO;
import domain.FinAsset;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/finasset")
public class FinAssetServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        FinAssetDAO dao = new FinAssetDAO();
        TikerDAO tikerDAO = new TikerDAO();

        request.setAttribute("assets", dao.findAll());
        request.setAttribute("tikers", tikerDAO.findAll());

        request.getRequestDispatcher("/views/finasset.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        FinAssetDAO dao = new FinAssetDAO();

        int tikerId = Integer.parseInt(request.getParameter("tikerId"));
        String registration = request.getParameter("registration");
        String date = request.getParameter("dataRegistration");
        String emitent = request.getParameter("emitent");
        String form = request.getParameter("formIssue");

        double principal = 0;
        int amount = 0;

        try {
            principal = Double.parseDouble(request.getParameter("principal"));
        } catch (Exception ignored) {}

        try {
            amount = Integer.parseInt(request.getParameter("amount"));
        } catch (Exception ignored) {}

        FinAsset f = new FinAsset(
                tikerId,
                registration,
                date,
                emitent,
                form,
                principal,
                amount
        );

        dao.insert(f);

        response.sendRedirect(request.getContextPath() + "/finasset");
    }
}