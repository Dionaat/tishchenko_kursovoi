package controller;

import dao.BondDAO;
import dao.FinAssetDAO;
import domain.Bond;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/editbond")
public class EditBondServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        BondDAO dao = new BondDAO();
        FinAssetDAO faDao = new FinAssetDAO();

        int id = Integer.parseInt(request.getParameter("id"));

        request.setAttribute("bondEdit", dao.findById(id));
        request.setAttribute("bonds", dao.findAll());
        request.setAttribute("assets", faDao.findAll());

        request.getRequestDispatcher("/views/editbond.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        BondDAO dao = new BondDAO();

        int id = Integer.parseInt(request.getParameter("id"));

        dao.update(new Bond(
                id,
                Integer.parseInt(request.getParameter("finAssetId")),
                request.getParameter("dataRepayment"),
                Integer.parseInt(request.getParameter("couponsAmount")),
                Double.parseDouble(request.getParameter("couponsRate"))
        ));

        response.sendRedirect(request.getContextPath() + "/bond");
    }
}