<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>体育场馆票务系统</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-container">
            <a href="${pageContext.request.contextPath}/index.jsp" class="navbar-brand">体育场馆票务系统</a>
            <div class="navbar-links">
                <c:choose>
                    <c:when test="${sessionScope.admin != null}">
                        <%-- 管理员导航菜单 --%>
                        <a href="${pageContext.request.contextPath}/admin/events">赛事管理</a>
                        <a href="${pageContext.request.contextPath}/admin/tickets">票务管理</a>
                        <a href="${pageContext.request.contextPath}/admin/users">用户管理</a>
                        <a href="${pageContext.request.contextPath}/admin/messages">留言管理</a>
                        <a href="${pageContext.request.contextPath}/logout">退出登录</a>
                    </c:when>
                    <c:when test="${sessionScope.user != null}">
                        <%-- 普通用户导航菜单 --%>
                        <a href="${pageContext.request.contextPath}/events">赛事信息</a>
                        <a href="${pageContext.request.contextPath}/tickets">购票系统</a>
                        <a href="${pageContext.request.contextPath}/messages">留言板</a>
                        <a href="${pageContext.request.contextPath}/logout">退出登录</a>
                    </c:when>
                    <c:otherwise>
                        <%-- 未登录用户导航菜单 --%>
                        <a href="${pageContext.request.contextPath}/login.jsp">登录</a>
                        <a href="${pageContext.request.contextPath}/register.jsp">注册</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </nav>

    <div class="container">
        <c:choose>
            <c:when test="${sessionScope.admin != null}">
                <%-- 管理员欢迎界面 --%>
                <div class="card">
                    <h1>管理员控制面板</h1>
                    <p>欢迎回来，${sessionScope.admin.username}！</p>
                    <div class="admin-menu">
                        <h2>快速操作</h2>
                        <ul>
                            <li><a href="${pageContext.request.contextPath}/admin/events/add">添加新赛事</a></li>
                            <li><a href="${pageContext.request.contextPath}/admin/tickets/stats">查看票务统计</a></li>
                            <li><a href="${pageContext.request.contextPath}/admin/messages">查看用户留言</a></li>
                        </ul>
                    </div>
                </div>
            </c:when>
            <c:when test="${sessionScope.user != null}">
                <%-- 普通用户欢迎界面 --%>
                <div class="card">
                    <h1>欢迎来到体育场馆票务系统</h1>
                    <p>您好，${sessionScope.user.username}！</p>
                    <div class="user-menu">
                        <h2>快速导航</h2>
                        <ul>
                            <li><a href="${pageContext.request.contextPath}/events">浏览最新赛事</a></li>
                            <li><a href="${pageContext.request.contextPath}/tickets">查看我的票务</a></li>
                            <li><a href="${pageContext.request.contextPath}/messages">查看留言板</a></li>
                        </ul>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <%-- 未登录用户欢迎界面 --%>
                <div class="card">
                    <h1>欢迎来到体育场馆票务系统</h1>
                    <p>请先登录或注册以使用完整功能。</p>
                    <div class="login-options">
                        <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-primary">登录</a>
                        <a href="${pageContext.request.contextPath}/register.jsp" class="btn btn-secondary">注册新用户</a>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html> 