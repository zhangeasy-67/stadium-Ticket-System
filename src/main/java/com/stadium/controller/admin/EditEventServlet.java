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

@WebServlet("/admin/events/edit")
public class EditEventServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String eventId = request.getParameter("id");
        try {
            Event event = eventDao.findById(Integer.parseInt(eventId));
            if (event != null) {
                request.setAttribute("event", event);
                request.getRequestDispatcher("/WEB-INF/admin/events/edit.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "赛事不存在");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取赛事信息失败");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        Event event = new Event();
        event.setEventId(Integer.parseInt(request.getParameter("eventId")));
        event.setEventName(request.getParameter("eventName"));
        event.setEventType(request.getParameter("eventType"));
        event.setTimeSchedule(request.getParameter("timeSchedule"));
        event.setStadium(request.getParameter("stadium"));
        event.setSeatsTotal(Integer.parseInt(request.getParameter("seatsTotal")));
        event.setSeatsAvailable(Integer.parseInt(request.getParameter("seatsAvailable")));
        event.setTicketPrice(new BigDecimal(request.getParameter("ticketPrice")));
        
        try {
            if (eventDao.update(event)) {
                response.sendRedirect(request.getContextPath() + "/admin/events");
            } else {
                request.setAttribute("error", "更新赛事失败");
                request.setAttribute("event", event);
                request.getRequestDispatcher("/WEB-INF/admin/events/edit.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "更新赛事失败");
            request.setAttribute("event", event);
            request.getRequestDispatcher("/WEB-INF/admin/events/edit.jsp").forward(request, response);
        }
    }
} 