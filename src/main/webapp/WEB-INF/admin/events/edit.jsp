<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>编辑赛事</title>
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
            <h1>编辑赛事</h1>
            
            <form action="${pageContext.request.contextPath}/admin/events/edit" method="post" class="form">
                <input type="hidden" name="eventId" value="${event.eventId}">
                
                <div class="form-group">
                    <label for="eventName">赛事名称：</label>
                    <input type="text" id="eventName" name="eventName" value="${event.eventName}" required>
                </div>
                
                <div class="form-group">
                    <label for="eventType">赛事类型：</label>
                    <input type="text" id="eventType" name="eventType" value="${event.eventType}" required>
                </div>
                
                <div class="form-group">
                    <label for="timeSchedule">时间安排：</label>
                    <input type="text" id="timeSchedule" name="timeSchedule" value="${event.timeSchedule}" required>
                </div>
                
                <div class="form-group">
                    <label for="stadium">场馆：</label>
                    <input type="text" id="stadium" name="stadium" value="${event.stadium}" required>
                </div>
                
                <div class="form-group">
                    <label for="seatsTotal">总座位数：</label>
                    <input type="number" id="seatsTotal" name="seatsTotal" value="${event.seatsTotal}" required>
                </div>
                
                <div class="form-group">
                    <label for="seatsAvailable">可用座位：</label>
                    <input type="number" id="seatsAvailable" name="seatsAvailable" value="${event.seatsAvailable}" required>
                </div>
                
                <div class="form-group">
                    <label for="ticketPrice">票价：</label>
                    <input type="number" id="ticketPrice" name="ticketPrice" value="${event.ticketPrice}" step="0.01" required>
                </div>
                
                <div class="form-group">
                    <button type="submit" class="btn btn-primary">保存修改</button>
                    <a href="${pageContext.request.contextPath}/admin/events" class="btn btn-secondary">返回列表</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html> 