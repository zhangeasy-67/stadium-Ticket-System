<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>编辑用户</title>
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
            <h1>编辑用户</h1>
            
            <form action="${pageContext.request.contextPath}/admin/users/edit" method="post" class="form">
                <input type="hidden" name="userId" value="${user.userId}">
                
                <div class="form-group">
                    <label for="username">用户名：</label>
                    <input type="text" id="username" name="username" value="${user.username}" required>
                </div>
                
                <div class="form-group">
                    <label for="phoneNumber">手机号码：</label>
                    <input type="tel" id="phoneNumber" name="phoneNumber" value="${user.phoneNumber}">
                </div>
                
                <div class="form-group">
                    <label for="email">电子邮箱：</label>
                    <input type="email" id="email" name="email" value="${user.email}">
                </div>
                
                <div class="form-group">
                    <label for="userType">用户类型：</label>
                    <select id="userType" name="userType">
                        <option value="一般用户" ${user.userType == '一般用户' ? 'selected' : ''}>一般用户</option>
                        <option value="VIP用户" ${user.userType == 'VIP用户' ? 'selected' : ''}>VIP用户</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <button type="submit" class="btn btn-primary">保存修改</button>
                    <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">返回列表</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html> 