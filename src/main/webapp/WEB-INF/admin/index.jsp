<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>管理员控制面板</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .dashboard-stats {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1.5rem;
            margin-bottom: 2rem;
        }
        
        .admin-stats {
            margin-bottom: 2rem;
        }
        
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1.5rem;
            margin-top: 1rem;
        }
        
        .stat-card {
            background: linear-gradient(135deg, #3498db, #2980b9);
            color: white;
            padding: 1.5rem;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            text-align: center;
        }
        
        .stat-card h3 {
            margin: 0;
            font-size: 1.1rem;
            opacity: 0.9;
        }
        
        .stat-card .stat-number {
            font-size: 2rem;
            font-weight: bold;
            margin: 0.5rem 0;
            color: white;
        }
        
        .quick-actions {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1rem;
            margin-bottom: 2rem;
        }
        
        .action-card {
            background: white;
            padding: 1.5rem;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            text-align: center;
        }
        
        .action-card a {
            text-decoration: none;
            color: #2c3e50;
        }
        
        .action-card:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
            transition: all 0.3s ease;
        }
    </style>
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

            <h2>快速操作</h2>
            <div class="quick-actions">
                <div class="action-card">
                    <a href="${pageContext.request.contextPath}/admin/events/add">
                        <h3>添加新赛事</h3>
                        <p>创建新的赛事信息</p>
                    </a>
                </div>
                <div class="action-card">
                    <a href="${pageContext.request.contextPath}/admin/tickets">
                        <h3>票务管理</h3>
                        <p>查看和管理订票信息</p>
                    </a>
                </div>
                <div class="action-card">
                    <a href="${pageContext.request.contextPath}/admin/users">
                        <h3>用户管理</h3>
                        <p>管理用户账户</p>
                    </a>
                </div>
                <div class="action-card">
                    <a href="${pageContext.request.contextPath}/admin/messages">
                        <h3>留言管理</h3>
                        <p>查看用户留言</p>
                    </a>
                </div>
            </div>

            <h2>系统信息</h2>
            <div class="card">
                <p><strong>系统名称：</strong>体育场馆票务管理系统</p>
                <p><strong>当前版本：</strong>1.0.0</p>
                <p><strong>系统时间：</strong>${systemTime}</p>
                <p><strong>服务器状态：</strong>正常运行</p>
            </div>
        </div>
    </div>
</body>
</html> 