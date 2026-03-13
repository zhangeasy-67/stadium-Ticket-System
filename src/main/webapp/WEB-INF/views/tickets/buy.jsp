<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>购买门票</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="card">
            <h1>购买门票</h1>
            
            <div class="event-info">
                <h2>${event.eventName}</h2>
                <p>赛事类型：${event.eventType}</p>
                <p>举办场馆：${event.stadium}</p>
                <p>比赛时间：${event.timeSchedule}</p>
                <p>可用座位：${event.seatsAvailable}</p>
                <p>票价：${event.ticketPrice}元</p>
            </div>
            
            <form action="${pageContext.request.contextPath}/tickets/buy" method="post" class="form">
                <input type="hidden" name="eventId" value="${event.eventId}">
                
                <div class="form-group">
                    <label for="seatId">选择座位：</label>
                    <select id="seatId" name="seatId" required>
                        <c:forEach begin="1" end="${event.seatsAvailable}" var="seat">
                            <option value="A${seat}">A${seat}</option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <button type="submit" class="btn btn-primary">确认购买</button>
                    <a href="${pageContext.request.contextPath}/events" class="btn btn-secondary">返回列表</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html> 