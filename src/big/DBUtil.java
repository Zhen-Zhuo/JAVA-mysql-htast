package big;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtil {
    // MySQL 8.x/9.x的连接URL
    private static final String URL = "jdbc:mysql://localhost:3306/hospital?useSSL=false&characterEncoding=utf8&serverTimezone=Asia/Shanghai";
    private static final String USER = "root"; // 你的MySQL用户名
    private static final String PASSWORD = "12345678"; // 你的MySQL密码

    // MySQL 8.x/9.x 驱动类名
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL驱动加载成功！");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("MySQL驱动加载失败！请检查驱动是否正确导入");
        }
    }

    // 获取数据库连接
    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("数据库连接成功！");
            return conn;
        } catch (SQLException e) {
            System.err.println("数据库连接失败！");
            e.printStackTrace();
            throw e;
        }
    }

    // 测试数据库连接
    public static boolean testConnection() {
        Connection conn = null;
        try {
            conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            close(conn, null, null);
        }
    }

    // 关闭连接
    public static void close(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("数据库连接已关闭");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 关闭Statement
    public static void close(Statement stmt) {
        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 关闭ResultSet
    public static void close(ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 关闭所有资源
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        close(rs);
        close(stmt);
        close(conn);
    }

    // 关闭Connection和Statement
    public static void close(Connection conn, Statement stmt) {
        close(stmt);
        close(conn);
    }

    // 测试方法
    public static void main(String[] args) {
        System.out.println("测试数据库连接...");
        if (testConnection()) {
            System.out.println("数据库连接测试成功！");
        } else {
            System.out.println("数据库连接测试失败！");
        }
    }
}