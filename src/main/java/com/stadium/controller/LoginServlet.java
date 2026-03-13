package com.stadium.controller;

import com.stadium.dao.UserDao;
import com.stadium.dao.AdminDao;
import com.stadium.model.User;
import com.stadium.model.Admin;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(LoginServlet.class.getName());
    private UserDao userDao = new UserDao();
    private AdminDao adminDao = new AdminDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String userType = request.getParameter("userType");

        LOGGER.info("登录请求 - 用户名: " + username + ", 用户类型: " + userType);

        try {
            if ("admin".equals(userType)) {
                // 管理员登录
                LOGGER.info("尝试管理员登录");
                Admin admin = adminDao.login(username, password);
                if (admin != null) {
                    LOGGER.info("管理员登录成功: " + username);
                    HttpSession session = request.getSession();
                    session.setAttribute("admin", admin);
                    response.sendRedirect(request.getContextPath() + "/admin");
                    return;
                }
                LOGGER.warning("管理员登录失败: " + username);
            } else {
                // 普通用户登录
                LOGGER.info("尝试普通用户登录");
                User user = userDao.login(username, password);
                if (user != null) {
                    LOGGER.info("普通用户登录成功: " + username);
                    HttpSession session = request.getSession();
                    session.setAttribute("user", user);
                    response.sendRedirect(request.getContextPath() + "/index.jsp");
                    return;
                }
                LOGGER.warning("普通用户登录失败: " + username);
            }

            // 登录失败
            request.setAttribute("error", "用户名或密码错误");
            LOGGER.info("用户名或密码错误: " + username);
            request.getRequestDispatcher("login.jsp").forward(request, response);

        } catch (SQLException e) {
            // 数据库异常处理
            LOGGER.log(Level.SEVERE, "数据库错误: " + e.getMessage(), e);
            request.setAttribute("error", "数据库错误: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } catch (Exception e) {
            // 捕获所有其他异常
            LOGGER.log(Level.SEVERE, "系统错误: " + e.getMessage(), e);
            request.setAttribute("error", "系统错误: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
