<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>管理员控制面板</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-container">
            <a href="${pageContext.request.contextPath}/admin/index.jsp" class="navbar-brand">管理员控制面板</a>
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
            <h1>管理员控制面板</h1>
            <p>欢迎回来，${sessionScope.admin.username}！</p>
            
            <div class="admin-stats">
                <h2>系统概况</h2>
                <div class="stats-grid">
                    <div class="stat-card">
                        <h3>用户总数</h3>
                        <p class="stat-number">${userCount}</p>
                    </div>
                    <div class="stat-card">
                        <h3>赛事总数</h3>
                        <p class="stat-number">${eventCount}</p>
                    </div>
                    <div class="stat-card">
                        <h3>订票总数</h3>
                        <p class="stat-number">${ticketCount}</p>
                    </div>
                    <div class="stat-card">
                        <h3>留言总数</h3>
                        <p class="stat-number">${messageCount}</p>
                    </div>
                </div>
            </div>

            <div class="admin-menu">
                <h2>快速操作</h2>
                <div class="menu-grid">
                    <a href="${pageContext.request.contextPath}/admin/events/add" class="menu-item">
                        <h3>添加新赛事</h3>
                        <p>发布新的赛事信息</p>
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/tickets/stats" class="menu-item">
                        <h3>票务统计</h3>
                        <p>查看票务销售情况</p>
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/users" class="menu-item">
                        <h3>用户管理</h3>
                        <p>管理系统用户</p>
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/messages" class="menu-item">
                        <h3>留言管理</h3>
                        <p>查看用户留言</p>
                    </a>
                </div>
            </div>
        </div>
    </div>

    <style>
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1rem;
            margin: 1rem 0;
        }
        
        .stat-card {
            background: #fff;
            padding: 1rem;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            text-align: center;
        }
        
        .stat-number {
            font-size: 2rem;
            font-weight: bold;
            color: #3498db;
        }
        
        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1rem;
            margin: 1rem 0;
        }
        
        .menu-item {
            background: #fff;
            padding: 1.5rem;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            text-decoration: none;
            color: #333;
            transition: transform 0.2s;
        }
        
        .menu-item:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }
        
        .menu-item h3 {
            color: #2c3e50;
            margin-bottom: 0.5rem;
        }
        
        .menu-item p {
            color: #666;
            margin: 0;
        }
    </style>
</body>
</html> 