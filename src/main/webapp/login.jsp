<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>登录</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="form-container">
        <h2>用户登录</h2>
        <% if(request.getAttribute("error") != null) { %>
            <div class="alert alert-error">${error}</div>
        <% } %>
        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="form-group">
                <label for="username">用户名：</label>
                <input type="text" id="username" name="username" required>
            </div>
            <div class="form-group">
                <label for="password">密码：</label>
                <input type="password" id="password" name="password" required>
            </div>
            <div class="form-group">
                <label for="userType">用户类型：</label>
                <select id="userType" name="userType" class="form-control">
                    <option value="user">普通用户</option>
                    <option value="admin">管理员</option>
                </select>
            </div>
            <div class="form-group">
                <button type="submit" class="btn btn-primary">登录</button>
                <a href="${pageContext.request.contextPath}/register.jsp">注册新用户</a>
            </div>
        </form>
    </div>
</body>
</html> 