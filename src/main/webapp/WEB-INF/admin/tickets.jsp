<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>票务管理</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-container">
            <a href="${pageContext.request.contextPath}/admin" class="navbar-brand">管理员控制面板</a>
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
            <h1>票务管理</h1>
            
            <table class="table">
                <thead>
                    <tr>
                        <th>订单ID</th>
                        <th>用户ID</th>
                        <th>赛事名称</th>
                        <th>座位号</th>
                        <th>购买时间</th>
                        <th>订单状态</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${tickets}" var="ticket">
                        <tr>
                            <td>${ticket.salesId}</td>
                            <td>${ticket.userId}</td>
                            <td>${ticket.event.eventName}</td>
                            <td>${ticket.seatId}</td>
                            <td><fmt:formatDate value="${ticket.purchaseTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                            <td>${ticket.orderStatus}</td>
                            <td>
                                <form action="${pageContext.request.contextPath}/admin/tickets/delete" method="post" style="display:inline;">
                                    <input type="hidden" name="id" value="${ticket.salesId}">
                                    <button type="submit" onclick="return confirm('确定要删除这个订单吗？')" class="btn btn-danger btn-sm">删除</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html> 