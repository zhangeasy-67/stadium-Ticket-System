package com.stadium.controller.admin;

import com.stadium.dao.MessageDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/messages/delete")
public class DeleteMessageServlet extends HttpServlet {
    private MessageDao messageDao = new MessageDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String messageId = request.getParameter("id");
        
        try {
            if (messageDao.deleteMessage(Integer.parseInt(messageId))) {
                response.sendRedirect(request.getContextPath() + "/admin/messages");
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "删除留言失败");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "删除留言失败");
        }
    }
} 