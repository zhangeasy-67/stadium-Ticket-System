package com.stadium.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;
import java.util.stream.Collectors;

public class DatabaseInitializer {
    public static void initialize() {
        try {
            // 读取 SQL 文件
            InputStream is = DatabaseInitializer.class.getClassLoader().getResourceAsStream("sql/init.sql");
            if (is == null) {
                System.err.println("无法找到初始化 SQL 文件");
                return;
            }
            
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
                String sql = reader.lines().collect(Collectors.joining("\n"));
            
                // 执行 SQL
                try (Connection conn = DBUtil.getConnection();
                     Statement stmt = conn.createStatement()) {
                    for (String statement : sql.split(";")) {
                        if (!statement.trim().isEmpty()) {
                            stmt.execute(statement);
                        }
                    }
                    System.out.println("数据库初始化成功");
                }
            } catch (Exception e) {
                System.err.println("数据库初始化失败：" + e.getMessage());
                e.printStackTrace();
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
} 