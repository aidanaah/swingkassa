import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/cashierdb";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void init() throws SQLException {
        try (Connection c = getConnection(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS orders ("
                    + "id SERIAL PRIMARY KEY, "
                    + "table_number INT NOT NULL CHECK (table_number > 0), "
                    + "dish_name VARCHAR(100) NOT NULL, "
                    + "quantity INT NOT NULL CHECK (quantity > 0), "
                    + "price INT NOT NULL CHECK (price >= 0), "
                    + "status VARCHAR(10) NOT NULL DEFAULT 'OPEN' CHECK (status IN ('OPEN', 'PAID')))");
            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM orders")) {
                rs.next();
                if (rs.getInt(1) == 0) {
                    st.execute("INSERT INTO orders (table_number, dish_name, quantity, price, status) VALUES "
                            + "(1, 'Бешбармақ', 2, 4500, 'OPEN'), "
                            + "(1, 'Шай', 2, 600, 'OPEN'), "
                            + "(2, 'Цезарь', 1, 3200, 'OPEN'), "
                            + "(3, 'Борщ', 3, 1800, 'PAID'), "
                            + "(4, 'Лимонад', 2, 1200, 'OPEN')");
                }
            }
        }
    }
}
