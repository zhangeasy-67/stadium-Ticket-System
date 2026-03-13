package com.stadium.controller;

import com.stadium.dao.UserDao;
import com.stadium.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        try {
            // 检查用户名是否已存在
            if (userDao.findByUsername(username) != null) {
                request.setAttribute("error", "用户名已存在");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }

            // 创建新用户
            User user = new User(username, password, phone, email);
            
            if (userDao.insert(user)) {
                // 注册成功，重定向到登录页面
                response.sendRedirect("login.jsp");
            } else {
                request.setAttribute("error", "注册失败，请稍后重试");
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "系统错误，请稍后重试");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
} 