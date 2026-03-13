package com.stadium.controller;

import com.stadium.dao.MessageDao;
import com.stadium.model.Message;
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

@WebServlet("/messages")
public class MessageServlet extends HttpServlet {
    private MessageDao messageDao = new MessageDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Message> messages = messageDao.getAllMessages();
            request.setAttribute("messages", messages);
            request.getRequestDispatcher("/WEB-INF/views/messages.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取留言信息失败");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        
        String content = request.getParameter("content");
        if (content == null || content.trim().isEmpty()) {
            request.setAttribute("error", "留言内容不能为空");
            doGet(request, response);
            return;
        }
        
        try {
            Message message = new Message();
            message.setUserId(user.getUserId());
            message.setMessageContent(content);
            
            if (messageDao.addMessage(message)) {
                response.sendRedirect(request.getContextPath() + "/messages");
            } else {
                request.setAttribute("error", "发布留言失败");
                doGet(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "发布留言失败");
        }
    }
} 