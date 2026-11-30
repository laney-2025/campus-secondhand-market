package com.campus.market.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBUtil {
    private static final Properties PROPS = new Properties();
    private static String driver;
    private static String url;
    private static String username;
    private static String password;

    static {
        try (InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) throw new RuntimeException("找不到 db.properties");
            PROPS.load(in);
            driver = PROPS.getProperty("db.driver");
            // 环境变量优先，便于 Docker 部署时外置配置
            url      = envOrDefault("DB_URL",      PROPS.getProperty("db.url"));
            username = envOrDefault("DB_USERNAME", PROPS.getProperty("db.username"));
            password = envOrDefault("DB_PASSWORD", PROPS.getProperty("db.password"));
            Class.forName(driver);
        } catch (IOException | ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private static String envOrDefault(String key, String defaultValue) {
        String v = System.getenv(key);
        return (v == null || v.trim().isEmpty()) ? defaultValue : v;
    }

    private DBUtil() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
