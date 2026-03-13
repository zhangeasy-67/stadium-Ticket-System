package com.stadium.controller.admin;

import com.stadium.dao.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();
    private UserDao userDao = new UserDao();
    private TicketDao ticketDao = new TicketDao();
    private MessageDao messageDao = new MessageDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // 获取统计数据并打印调试信息
            int eventCount = eventDao.getCount();
            System.out.println("Event Count: " + eventCount);
            
            int userCount = userDao.getCount();
            System.out.println("User Count: " + userCount);
            
            int ticketCount = ticketDao.getCount();
            System.out.println("Ticket Count: " + ticketCount);
            
            int messageCount = messageDao.getCount();
            System.out.println("Message Count: " + messageCount);
            
            // 设置属性
            request.setAttribute("eventCount", eventCount);
            request.setAttribute("userCount", userCount);
            request.setAttribute("ticketCount", ticketCount);
            request.setAttribute("messageCount", messageCount);
            
            // 设置系统时间
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            request.setAttribute("systemTime", sdf.format(new Date()));
            
            // 转发到JSP页面
            request.getRequestDispatcher("/WEB-INF/admin/index.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("SQL Error: " + e.getMessage());
            request.setAttribute("error", "获取统计数据失败: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/admin/index.jsp").forward(request, response);
        }
    }
} 