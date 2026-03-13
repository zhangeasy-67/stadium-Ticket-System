package com.stadium.controller.admin;

import com.stadium.dao.EventDao;
import com.stadium.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;

@WebServlet("/admin/events/add")
public class AddEventServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/admin/events/add.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        try {
            Event event = new Event();
            event.setEventName(request.getParameter("eventName"));
            event.setEventType(request.getParameter("eventType"));
            event.setTimeSchedule(request.getParameter("timeSchedule"));
            event.setStadium(request.getParameter("stadium"));
            int seatsTotal = Integer.parseInt(request.getParameter("totalSeats"));
            event.setSeatsTotal(seatsTotal);
            event.setSeatsAvailable(seatsTotal);
            event.setTicketPrice(new BigDecimal(request.getParameter("ticketPrice")));
            
            if (eventDao.insert(event)) {
                response.sendRedirect(request.getContextPath() + "/admin/events");
            } else {
                request.setAttribute("error", "添加赛事失败");
                request.getRequestDispatcher("/admin/events/add.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "系统错误，请稍后重试");
            request.getRequestDispatcher("/admin/events/add.jsp").forward(request, response);
        }
    }
} 