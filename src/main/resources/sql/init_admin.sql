USE stadium_db;

-- 创建管理员表
CREATE TABLE IF NOT EXISTS admin_info (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'admin'
);

-- 检查是否已存在默认管理员账号
INSERT INTO admin_info (username, password, role)
SELECT 'admin', 'admin123', 'admin'
WHERE NOT EXISTS (
    SELECT 1 FROM admin_info WHERE username = 'admin'
); 