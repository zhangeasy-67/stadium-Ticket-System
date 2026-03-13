<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>我的票务</title>
    <meta charset="UTF-8">
    <style>
        .tickets-container {
            width: 80%;
            margin: 20px auto;
        }
        .ticket-card {
            border: 1px solid #ddd;
            margin: 10px 0;
            padding: 15px;
            border-radius: 5px;
            background-color: #f9f9f9;
        }
        .ticket-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 10px;
        }
        .ticket-title {
            font-size: 1.2em;
            font-weight: bold;
            color: #333;
        }
        .ticket-status {
            padding: 5px 10px;
            border-radius: 3px;
            font-size: 0.9em;
        }
        .status-active {
            background-color: #e8f5e9;
            color: #2e7d32;
        }
        .status-used {
            background-color: #eeeeee;
            color: #757575;
        }
        .ticket-info {
            margin: 10px 0;
            color: #666;
        }
        .ticket-time {
            color: #888;
            font-size: 0.9em;
            margin-top: 10px;
        }
    </style>
</head>
<body>
    <div class="tickets-container">
        <h1>我的票务</h1>
        
        <c:forEach items="${tickets}" var="ticket">
            <div class="ticket-card">
                <div class="ticket-header">
                    <div class="ticket-title">${ticket.event.eventName}</div>
                    <div class="ticket-status ${ticket.orderStatus == '已订票' ? 'status-active' : 'status-used'}">
                        ${ticket.orderStatus}
                    </div>
                </div>
                <div class="ticket-info">
                    <p>赛事类型：${ticket.event.eventType}</p>
                    <p>举办场馆：${ticket.event.stadium}</p>
                    <p>座位号：${ticket.seatId}</p>
                    <p>比赛时间：${ticket.event.timeSchedule}</p>
                </div>
                <div class="ticket-time">
                    购票时间：<fmt:formatDate value="${ticket.purchaseTime}" pattern="yyyy-MM-dd HH:mm:ss"/>
                </div>
            </div>
        </c:forEach>
        
        <c:if test="${empty tickets}">
            <p>暂无票务信息</p>
        </c:if>
        
        <p>
            <a href="${pageContext.request.contextPath}/events">购买新票</a> |
            <a href="${pageContext.request.contextPath}/index.jsp">返回首页</a>
        </p>
    </div>
</body>
</html> 