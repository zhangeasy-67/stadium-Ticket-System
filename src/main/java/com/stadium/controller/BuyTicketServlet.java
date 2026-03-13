package com.stadium.controller;

import com.stadium.dao.EventDao;
import com.stadium.dao.TicketDao;
import com.stadium.model.Event;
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

@WebServlet("/tickets/buy")
public class BuyTicketServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();
    private TicketDao ticketDao = new TicketDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 检查用户是否登录
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        
        String eventId = request.getParameter("eventId");
        try {
            Event event = eventDao.findById(Integer.parseInt(eventId));
            if (event != null && event.getSeatsAvailable() > 0) {
                request.setAttribute("event", event);
                request.getRequestDispatcher("/WEB-INF/views/tickets/buy.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "赛事不存在或已售罄");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取赛事信息失败");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        
        int eventId = Integer.parseInt(request.getParameter("eventId"));
        String seatId = request.getParameter("seatId");
        
        try {
            Event event = eventDao.findById(eventId);
            if (event != null && event.getSeatsAvailable() > 0) {
                Ticket ticket = new Ticket();
                ticket.setUserId(user.getUserId());
                ticket.setEventId(eventId);
                ticket.setSeatId(seatId);
                
                if (ticketDao.purchaseTicket(ticket)) {
                    // 更新可用座位数
                    event.setSeatsAvailable(event.getSeatsAvailable() - 1);
                    eventDao.update(event);
                    
                    response.sendRedirect(request.getContextPath() + "/tickets");
                } else {
                    request.setAttribute("error", "购票失败");
                    request.setAttribute("event", event);
                    request.getRequestDispatcher("/WEB-INF/views/tickets/buy.jsp").forward(request, response);
                }
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "赛事不存在或已售罄");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "购票失败");
        }
    }
} 