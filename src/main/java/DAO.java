import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAO {

    public List<Order> getAll() throws SQLException {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT id, table_number, dish_name, quantity, price, status FROM orders ORDER BY id";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Order(rs.getInt("id"), rs.getInt("table_number"), rs.getString("dish_name"),
                        rs.getInt("quantity"), rs.getInt("price"), rs.getString("status")));
            }
        }
        return list;
    }

    public void insert(Order o) throws SQLException {
        String sql = "INSERT INTO orders (table_number, dish_name, quantity, price, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, o.getTableNumber());
            ps.setString(2, o.getDishName());
            ps.setInt(3, o.getQuantity());
            ps.setInt(4, o.getPrice());
            ps.setString(5, o.getStatus());
            ps.executeUpdate();
        }
    }

    public void update(Order o) throws SQLException {
        String sql = "UPDATE orders SET table_number = ?, dish_name = ?, quantity = ?, price = ?, status = ? WHERE id = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, o.getTableNumber());
            ps.setString(2, o.getDishName());
            ps.setInt(3, o.getQuantity());
            ps.setInt(4, o.getPrice());
            ps.setString(5, o.getStatus());
            ps.setInt(6, o.getId());
            ps.executeUpdate();
        }
    }

    public void updateStatus(int id, String status) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE orders SET status = ? WHERE id = ?")) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM orders WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
