import javax.swing.*;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            DBConnection.init(); // кестені жасайды (жоқ болса)
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Дерекқорға қосыла алмады:\n" + e.getMessage()
                            + "\n\nDBConnection.java ішіндегі құпиясөзді тексеріңіз және DataGrip-те cashierdb базасы бар екенін қараңыз.",
                    "Қате", JOptionPane.ERROR_MESSAGE);
            return;
        }
        SwingUtilities.invokeLater(() -> {
            AppStyle.install();
            new Dashboard().setVisible(true);
        });
    }
}
