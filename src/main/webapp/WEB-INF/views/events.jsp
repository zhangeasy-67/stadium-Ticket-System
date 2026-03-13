<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>赛事信息</title>
    <meta charset="UTF-8">
    <style>
        .events-container {
            width: 80%;
            margin: 20px auto;
        }
        .event-card {
            border: 1px solid #ddd;
            margin: 10px 0;
            padding: 15px;
            border-radius: 5px;
        }
        .event-title {
            font-size: 1.2em;
            font-weight: bold;
            color: #333;
        }
        .event-info {
            margin: 10px 0;
            color: #666;
        }
        .event-time {
            color: #888;
            font-size: 0.9em;
        }
    </style>
</head>
<body>
    <div class="events-container">
        <h1>赛事信息列表</h1>
        
        <c:forEach items="${events}" var="event">
            <div class="event-card">
                <div class="event-title">${event.eventName}</div>
                <div class="event-info">
                    <p>赛事类型：${event.eventType}</p>
                    <p>举办场馆：${event.stadium}</p>
                    <p>总座位数：${event.seatsTotal}</p>
                    <p>可用座位：${event.seatsAvailable}</p>
                    <p>比赛时间：${event.timeSchedule}</p>
                    <p>票价信息：${event.ticketPrice}</p>
                </div>
                <div class="event-actions">
                    <a href="${pageContext.request.contextPath}/tickets/buy?eventId=${event.eventId}" class="btn btn-primary">购买门票</a>
                </div>
            </div>
        </c:forEach>
        
        <c:if test="${empty events}">
            <p>暂无赛事信息</p>
        </c:if>
        
        <p><a href="${pageContext.request.contextPath}/index.jsp">返回首页</a></p>
    </div>
</body>
</html> 