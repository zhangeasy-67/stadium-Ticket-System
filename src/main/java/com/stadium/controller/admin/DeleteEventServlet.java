package com.stadium.controller.admin;

import com.stadium.dao.EventDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/events/delete")
public class DeleteEventServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String eventId = request.getParameter("id");
        
        try {
            if (eventDao.delete(Integer.parseInt(eventId))) {
                response.sendRedirect(request.getContextPath() + "/admin/events");
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "删除赛事失败");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "删除赛事失败");
        }
    }
} 