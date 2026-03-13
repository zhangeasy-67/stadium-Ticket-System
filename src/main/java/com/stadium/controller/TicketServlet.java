package com.stadium.controller;

import com.stadium.dao.TicketDao;
import com.stadium.model.Ticket;
import com.stadium.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/tickets")
public class TicketServlet extends HttpServlet {
    private TicketDao ticketDao = new TicketDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        
        try {
            List<Ticket> tickets = ticketDao.getTicketsByUserId(user.getUserId());
            request.setAttribute("tickets", tickets);
            request.getRequestDispatcher("/WEB-INF/views/tickets.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取票务信息失败");
        }
    }
} 