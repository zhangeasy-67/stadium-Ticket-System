<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>赛事管理</title>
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
            <h1>赛事管理</h1>
            
            <div class="toolbar">
                <a href="${pageContext.request.contextPath}/admin/events/add" class="btn btn-primary">添加赛事</a>
            </div>
            
            <table class="table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>赛事名称</th>
                        <th>类型</th>
                        <th>时间</th>
                        <th>场馆</th>
                        <th>总座位数</th>
                        <th>可用座位</th>
                        <th>票价</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${events}" var="event">
                        <tr>
                            <td>${event.eventId}</td>
                            <td>${event.eventName}</td>
                            <td>${event.eventType}</td>
                            <td>${event.timeSchedule}</td>
                            <td>${event.stadium}</td>
                            <td>${event.seatsTotal}</td>
                            <td>${event.seatsAvailable}</td>
                            <td>${event.ticketPrice}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/events/edit?id=${event.eventId}" class="btn btn-secondary btn-sm">编辑</a>
                                <form action="${pageContext.request.contextPath}/admin/events/delete" method="post" style="display:inline;">
                                    <input type="hidden" name="id" value="${event.eventId}">
                                    <button type="submit" onclick="return confirm('确定要删除这个赛事吗？')" class="btn btn-danger btn-sm">删除</button>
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