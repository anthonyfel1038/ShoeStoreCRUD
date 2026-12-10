package entity;
import core.DB;
import java.sql.*;
import java.util.*;
public class ProductsDAO implements DAO<Products> {
    private Products read(ResultSet rs) throws SQLException { return new Products(rs.getInt("Product_ID"), rs.getString("Product_Name"), rs.getString("Product_Description"), rs.getString("Product_Color"), rs.getDouble("Product_Size"), rs.getDouble("Product_Price")); }
    public Optional<Products> get(int id) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("SELECT * FROM Product WHERE Product_ID = ?")) {
            stmt.setInt(1,id);
            try (ResultSet rs = stmt.executeQuery()) { return rs.next() ? Optional.of(read(rs)) : Optional.empty(); }
        } catch (SQLException e) { throw new IllegalStateException("Database read failed",e); }
    }
    public List<Products> getAll() {
        List<Products> result = new ArrayList<>();
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("SELECT * FROM Product ORDER BY Product_ID"); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) result.add(read(rs));
            return result;
        } catch (SQLException e) { throw new IllegalStateException("Database read failed",e); }
    }
    public void insert(Products value) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("INSERT INTO Product (Product_Name, Product_Description, Product_Color, Product_Size, Product_Price) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setString(1, value.getName());
            stmt.setString(2, value.getDescription());
            stmt.setString(3, value.getColor());
            stmt.setDouble(4, value.getSize());
            stmt.setDouble(5, value.getPrice());
            stmt.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException("Database insert failed",e); }
    }
    public void update(Products value) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("UPDATE Product SET Product_Name=?, Product_Description=?, Product_Color=?, Product_Size=?, Product_Price=? WHERE Product_ID=?")) {
            stmt.setString(1, value.getName());
            stmt.setString(2, value.getDescription());
            stmt.setString(3, value.getColor());
            stmt.setDouble(4, value.getSize());
            stmt.setDouble(5, value.getPrice());
            stmt.setInt(6,value.getID());
            stmt.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException("Database update failed",e); }
    }
    public void delete(Products value) {
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement("DELETE FROM Product WHERE Product_ID=?")) {
            stmt.setInt(1,value.getID()); stmt.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException("Database delete failed",e); }
    }
    public List<String> getColumnNames() { return Arrays.asList("Product_ID", "Product_Name", "Product_Description", "Product_Color", "Product_Size", "Product_Price"); }
}
