<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>票务统计</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-container">
            <a href="${pageContext.request.contextPath}/admin/dashboard" class="navbar-brand">管理员控制面板</a>
            <div class="navbar-links">
                <a href="${pageContext.request.contextPath}/admin/events">赛事管理</a>
                <a href="${pageContext.request.contextPath}/admin/tickets">票务管理</a>
                <a href="${pageContext.request.contextPath}/admin/users">用户管理</a>
                <a href="${pageContext.request.contextPath}/admin/messages">留言管理</a>
                <a href="${pageContext.request.contextPath}/logout">退出登录</a>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="card">
            <h1>票务统计</h1>
            
            <div class="stats-overview">
                <div class="stat-card">
                    <h3>总票数</h3>
                    <div class="number">${totalTickets}</div>
                </div>
                <div class="stat-card">
                    <h3>已售票数</h3>
                    <div class="number">${soldTickets}</div>
                </div>
                <div class="stat-card">
                    <h3>总收入</h3>
                    <div class="number">
                        <fmt:formatNumber value="${totalRevenue}" type="currency" currencySymbol="￥"/>
                    </div>
                </div>
            </div>

            <h2>各赛事售票统计</h2>
            <table class="table">
                <thead>
                    <tr>
                        <th>赛事名称</th>
                        <th>总票数</th>
                        <th>已售</th>
                        <th>剩余</th>
                        <th>销售额</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${eventStats}" var="stat">
                        <tr>
                            <td>${stat.eventName}</td>
                            <td>${stat.totalTickets}</td>
                            <td>${stat.soldTickets}</td>
                            <td>${stat.remainingTickets}</td>
                            <td>
                                <fmt:formatNumber value="${stat.revenue}" type="currency" currencySymbol="￥"/>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html> 