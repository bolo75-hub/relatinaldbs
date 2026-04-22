package relationaldbs.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import relationaldbs.model.Product;

public class ProductDaoImpl implements ProductDao {

    private final static String postgresqlUrl = "jdbc:postgresql://localhost:5432/test";
    private final static String username = "postgres";
    private final static String password = "Admin";

    static String dropTableSQL = "drop table if exists products";
    static String createTableSQL = "CREATE TABLE IF NOT EXISTS products ("
            + "id serial PRIMARY KEY, "
            + "name VARCHAR(255), "
            + "description TEXT, "
            + "category VARCHAR(255), "
            + "subCategory VARCHAR(255), "
            + "price DOUBLE PRECISION, "
            + "brand VARCHAR(255), "
            + "stock INT"
            + ")";

    @Override
    public void createTableSQL() {
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement ps = conn.prepareStatement(createTableSQL);
             PreparedStatement drop = conn.prepareStatement(dropTableSQL)) {
            drop.executeUpdate();
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean insert(Product product) {
        String insertSQL = "insert into products(name, description, category, subCategory, price, brand, stock) "
                + "values(?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement ps = conn.prepareStatement(insertSQL)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setString(3, product.getCategory());
            ps.setString(4, product.getSubCategory());
            ps.setDouble(5, product.getPrice());
            ps.setString(6, product.getBrand());
            ps.setInt(7, product.getStock());

            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(long id) {
        String sql = "DELETE FROM products WHERE id = ?";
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
    public void update(Product product) {
        String sql = "UPDATE products SET name = ?, description = ?, category = ?, subCategory = ?, price = ?, brand = ?, stock = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getDescription());
            pstmt.setString(3, product.getCategory());
            pstmt.setString(4, product.getSubCategory());
            pstmt.setDouble(5, product.getPrice());
            pstmt.setString(6, product.getBrand());
            pstmt.setInt(7, product.getStock());
            pstmt.setLong(8, product.getId());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Product find(long id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Product(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getString("subCategory"),
                        rs.getDouble("price"),
                        rs.getString("brand"),
                        rs.getInt("stock")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection conn = DriverManager.getConnection(postgresqlUrl, username, password);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                products.add(new Product(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getString("subCategory"),
                        rs.getDouble("price"),
                        rs.getString("brand"),
                        rs.getInt("stock")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }
}
