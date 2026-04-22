package relationaldbs.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;
import relationaldbs.model.User;


public class UserDaoImpl implements UserDao {

    private final static String postgresqlUrl = "jdbc:postgresql://localhost:5432/test";

    private final static String username = "postgres";
    // The password required to connect
    private final static String password = "Admin";
    static String dropTableSQL = "drop table if exists users";
    static String createTableSQL = "CREATE TABLE IF NOT EXISTS users ("
            + "id serial PRIMARY KEY, "
            + "name VARCHAR(255), "
            + "password VARCHAR(255), "
            + "balance DOUBLE PRECISION, "
            + "isVIP BOOLEAN, "
            + "email VARCHAR(255), "
            + "age INT, "
            + "countryCode VARCHAR(10), "
            + "status VARCHAR(50)"
            + ")";

    @Override
    public void createTableSQL() {
        //the ingredients that we need to do the task
        /**
         * create an object of Connection to establish
         * a network connection with the database used in
         * our program
         */
        try (Connection conn =
                     DriverManager.getConnection(postgresqlUrl, username, password);
             /**
              * create an object of PreparedStatement which allows
              * us to prepare, send and execute sqls
              */
             PreparedStatement ps =
                     conn.prepareStatement(createTableSQL);
             PreparedStatement drop =
                     conn.prepareStatement(dropTableSQL);
        ) {

            drop.executeUpdate();
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean insert(User user) {
        //the ingredients that we need to do the task
        // insert sql
        String insertSQL =
                "insert into users(name, password, balance, isVIP, email, age, countryCode, status) "
                        + "values(?, ?, ?, ?, ?, ?, ?, ?)";
        /**
         * create an object of Connection to establish
         * a network connection with the database used in
         * our program
         */
        try (Connection conn =
                     DriverManager.getConnection(postgresqlUrl, username, password);
             /**
              * create an object of PreparedStatement which allows
              * us to prepare, send and execute sqls
              */
             PreparedStatement ps =
                     conn.prepareStatement(insertSQL);) {


            ps.setString(1, user.getName());

            ps.setString(2, user.getPassword());

            ps.setDouble(3, user.getBalance());

            ps.setBoolean(4, user.isVIP());

            ps.setString(5, user.getEmail());

            ps.setInt(6, user.getAge());

            ps.setString(7, user.getCountryCode());

            ps.setString(8, user.getStatus());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    public boolean delete(long id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE users SET name = ?, password = ?, balance = ?, isVIP = ?, email = ?, age = ?, countryCode = ?, status = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getPassword());
            pstmt.setDouble(3, user.getBalance());
            pstmt.setBoolean(4, user.isVIP());
            pstmt.setString(5, user.getEmail());
            pstmt.setInt(6, user.getAge());
            pstmt.setString(7, user.getCountryCode());
            pstmt.setString(8, user.getStatus());
            pstmt.setLong(9, user.getId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User find(long id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("password"),
                        rs.getDouble("balance"),
                        rs.getBoolean("isVIP"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("countryCode"),
                        rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public User find(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("password"),
                        rs.getDouble("balance"),
                        rs.getBoolean("isVIP"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("countryCode"),
                        rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("password"),
                        rs.getDouble("balance"),
                        rs.getBoolean("isVIP"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("countryCode"),
                        rs.getString("status")
                );
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
}