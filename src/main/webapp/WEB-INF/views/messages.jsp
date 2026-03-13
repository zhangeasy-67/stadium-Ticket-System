<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>留言板</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>留言板</h1>
        
        <c:if test="${sessionScope.user != null}">
            <div class="card">
                <form action="${pageContext.request.contextPath}/messages" method="post">
                    <c:if test="${not empty error}">
                        <div class="alert alert-error">${error}</div>
                    </c:if>
                    <textarea name="content" placeholder="请输入留言内容..." required></textarea>
                    <button type="submit" class="btn btn-primary">发布留言</button>
                </form>
            </div>
        </c:if>
        
        <div class="message-list">
            <c:forEach items="${messages}" var="message">
                <div class="message-card">
                    <div class="message-header">
                        <span>发布者：${message.user.username}</span>
                        <span>
                            <fmt:formatDate value="${message.postTime}" pattern="yyyy-MM-dd HH:mm:ss"/>
                        </span>
                    </div>
                    <div class="message-content">${message.messageContent}</div>
                </div>
            </c:forEach>
            
            <c:if test="${empty messages}">
                <p>暂无留言</p>
            </c:if>
        </div>
        
        <p><a href="${pageContext.request.contextPath}/index.jsp">返回首页</a></p>
    </div>
</body>
</html> 