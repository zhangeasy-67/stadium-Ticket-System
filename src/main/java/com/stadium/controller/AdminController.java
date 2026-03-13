package com.stadium.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin")
public class AdminController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // TODO: 获取统计数据
        // request.setAttribute("userCount", userDao.getUserCount());
        // request.setAttribute("eventCount", eventDao.getEventCount());
        // request.setAttribute("ticketCount", ticketDao.getTicketCount());
        // request.setAttribute("messageCount", messageDao.getMessageCount());
        
        request.getRequestDispatcher("/admin/index.jsp").forward(request, response);
    }
} 