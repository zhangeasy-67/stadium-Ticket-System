package com.stadium.controller.admin;

import com.stadium.dao.EventDao;
import com.stadium.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/events")
public class EventManageServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Event> events = eventDao.getAllEvents();
            request.setAttribute("events", events);
            request.getRequestDispatcher("/WEB-INF/admin/events.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取赛事列表失败");
        }
    }
} 