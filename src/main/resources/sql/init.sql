USE stadium_db;

-- 创建用户表
CREATE TABLE IF NOT EXISTS user_info (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    phone_number VARCHAR(20),
    email VARCHAR(100),
    user_type VARCHAR(20) DEFAULT '一般用户',
    register_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建管理员表
CREATE TABLE IF NOT EXISTS admin_info (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'admin'
);

-- 创建赛事表
CREATE TABLE IF NOT EXISTS event_info (
    event_id INT PRIMARY KEY AUTO_INCREMENT,
    event_name VARCHAR(100) NOT NULL,
    event_type VARCHAR(50) NOT NULL,
    time_schedule VARCHAR(50) NOT NULL,
    stadium VARCHAR(100) NOT NULL,
    seats_total INT NOT NULL,
    seats_available INT NOT NULL,
    ticket_price DECIMAL(10,2) NOT NULL
);

-- 创建票务表
CREATE TABLE IF NOT EXISTS ticket_sales_info (
    sales_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    event_id INT NOT NULL,
    seat_id VARCHAR(20) NOT NULL,
    purchase_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    order_status VARCHAR(20) DEFAULT '已订票',
    FOREIGN KEY (user_id) REFERENCES user_info(user_id),
    FOREIGN KEY (event_id) REFERENCES event_info(event_id)
);

-- 创建留言表
CREATE TABLE IF NOT EXISTS message_info (
    message_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    message_content TEXT NOT NULL,
    post_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user_info(user_id)
);

-- 插入默认管理员账号
INSERT INTO admin_info (username, password, role)
SELECT 'admin', 'admin123', 'admin'
WHERE NOT EXISTS (
    SELECT 1 FROM admin_info WHERE username = 'admin'
); 