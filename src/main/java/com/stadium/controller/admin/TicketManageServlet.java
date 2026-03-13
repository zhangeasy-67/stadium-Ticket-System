package com.stadium.controller.admin;

import com.stadium.dao.TicketDao;
import com.stadium.model.Ticket;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/tickets")
public class TicketManageServlet extends HttpServlet {
    private TicketDao ticketDao = new TicketDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Ticket> tickets = ticketDao.getAllTickets();
            request.setAttribute("tickets", tickets);
            request.getRequestDispatcher("/WEB-INF/admin/tickets.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取票务列表失败");
        }
    }
} 