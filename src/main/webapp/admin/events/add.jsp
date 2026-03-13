<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>添加赛事</title>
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
            <h1>添加新赛事</h1>
            
            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>
            
            <form action="${pageContext.request.contextPath}/admin/events/add" method="post" class="form">
                <div class="form-group">
                    <label for="eventName">赛事名称：</label>
                    <input type="text" id="eventName" name="eventName" required>
                </div>
                
                <div class="form-group">
                    <label for="eventType">赛事类型：</label>
                    <select id="eventType" name="eventType" required>
                        <option value="足球">足球</option>
                        <option value="篮球">篮球</option>
                        <option value="排球">排球</option>
                        <option value="其他">其他</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="timeSchedule">比赛时间：</label>
                    <input type="datetime-local" id="timeSchedule" name="timeSchedule" required>
                </div>
                
                <div class="form-group">
                    <label for="stadium">举办场馆：</label>
                    <input type="text" id="stadium" name="stadium" required>
                </div>
                
                <div class="form-group">
                    <label for="totalSeats">总座位数：</label>
                    <input type="number" id="totalSeats" name="totalSeats" min="1" required>
                </div>
                
                <div class="form-group">
                    <label for="ticketPrice">票价：</label>
                    <input type="number" id="ticketPrice" name="ticketPrice" min="0" step="0.01" required>
                </div>
                
                <div class="form-group">
                    <button type="submit" class="btn btn-primary">添加赛事</button>
                    <a href="${pageContext.request.contextPath}/admin/events" class="btn btn-secondary">返回列表</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html> 