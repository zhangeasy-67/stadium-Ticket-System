package com.stadium.controller.admin;

import com.stadium.dao.TicketDao;
import com.stadium.model.TicketStats;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/tickets/stats")
public class TicketStatsServlet extends HttpServlet {
    private TicketDao ticketDao = new TicketDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // 获取票务统计数据
            int totalTickets = ticketDao.getCount();
            int soldTickets = ticketDao.getSoldCount();
            double totalRevenue = ticketDao.getTotalRevenue();
            List<TicketStats> eventStats = ticketDao.getEventStats();

            request.setAttribute("totalTickets", totalTickets);
            request.setAttribute("soldTickets", soldTickets);
            request.setAttribute("totalRevenue", totalRevenue);
            request.setAttribute("eventStats", eventStats);

            request.getRequestDispatcher("/WEB-INF/admin/ticket-stats.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取票务统计失败");
        }
    }
} 