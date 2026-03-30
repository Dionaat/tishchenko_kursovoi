package controller;

import dao.TikerDAO;
import domain.Tiker;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/edittiker")
public class EditTikerServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        TikerDAO dao = new TikerDAO();

        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("tikerEdit", dao.findById(id));
        request.setAttribute("tikers", dao.findAll());

        request.getRequestDispatcher("/views/edittiker.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        TikerDAO dao = new TikerDAO();

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("nameTiker");
        String place = request.getParameter("dealPlace");

        dao.update(new Tiker(id, name, place));

        response.sendRedirect(request.getContextPath() + "/tiker");
    }
}