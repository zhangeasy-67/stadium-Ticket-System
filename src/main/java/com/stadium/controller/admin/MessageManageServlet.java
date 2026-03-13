package com.stadium.controller.admin;

import com.stadium.dao.MessageDao;
import com.stadium.model.Message;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/messages")
public class MessageManageServlet extends HttpServlet {
    private MessageDao messageDao = new MessageDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Message> messages = messageDao.getAllMessages();
            request.setAttribute("messages", messages);
            request.getRequestDispatcher("/WEB-INF/admin/messages.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "获取留言列表失败");
        }
    }
} 