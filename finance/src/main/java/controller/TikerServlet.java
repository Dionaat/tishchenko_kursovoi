package controller;

import dao.TikerDAO;
import domain.Tiker;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/tiker")
public class TikerServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        TikerDAO dao = new TikerDAO();
        List<Tiker> list = dao.findAll();

        request.setAttribute("tikers", list);
        request.getRequestDispatcher("/views/tiker.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        TikerDAO dao = new TikerDAO();

        String name = request.getParameter("nameTiker");
        String place = request.getParameter("dealPlace");

        dao.insert(new Tiker(name, place));

        response.sendRedirect(request.getContextPath() + "/tiker");
    }
}