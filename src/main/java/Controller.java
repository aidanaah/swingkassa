import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class Controller {
    private final DAO dao;
    private final JTable table;
    private final DefaultTableModel model;
    private final JLabel totalLabel;
    private final Component parent;

    public Controller(DAO dao, JTable table, DefaultTableModel model, JLabel totalLabel, Component parent) {
        this.dao = dao;
        this.table = table;
        this.model = model;
        this.totalLabel = totalLabel;
        this.parent = parent;
    }


    public void load() {
        try {
            List<Order> orders = dao.getAll();
            model.setRowCount(0);
            int openTotal = 0;
            for (Order o : orders) {
                model.addRow(new Object[]{o.getId(), o.getTableNumber(), o.getDishName(), o.getQuantity(),
                        o.getPrice(), o.getTotal(), o.getStatus()});
                if (Order.OPEN.equals(o.getStatus())) openTotal += o.getTotal();
            }
            totalLabel.setText("Төлеуге: " + openTotal + " ₸");
        } catch (SQLException e) {
            showError("Деректерді жүктеу қатесі: " + e.getMessage());
        }
    }

    public void add() {
        Order o = showForm("Жаңа тапсырыс", null);
        if (o == null) return;
        try {
            dao.insert(o);
            load();
        } catch (SQLException e) {
            showError("Қосу қатесі: " + e.getMessage());
        }
    }

    public void edit() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Алдымен кестеден жолды таңдаңыз");
            return;
        }
        Order old = rowToOrder(row);
        Order o = showForm("Тапсырысты өзгерту", old);
        if (o == null) return;
        o.setId(old.getId());
        try {
            dao.update(o);
            load();
        } catch (SQLException e) {
            showError("Өзгерту қатесі: " + e.getMessage());
        }
    }

    public void delete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Алдымен кестеден жолды таңдаңыз");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(parent, "Таңдалған тапсырысты жоясыз ба?",
                "Растау", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            dao.delete((Integer) model.getValueAt(row, 0));
            load();
        } catch (SQLException e) {
            showError("Жою қатесі: " + e.getMessage());
        }
    }

    public void pay() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Алдымен кестеден жолды таңдаңыз");
            return;
        }
        try {
            dao.updateStatus((Integer) model.getValueAt(row, 0), Order.PAID);
            load();
        } catch (SQLException e) {
            showError("Төлеу қатесі: " + e.getMessage());
        }
    }


    private Order rowToOrder(int row) {
        return new Order(
                (Integer) model.getValueAt(row, 0),
                (Integer) model.getValueAt(row, 1),
                String.valueOf(model.getValueAt(row, 2)),
                (Integer) model.getValueAt(row, 3),
                (Integer) model.getValueAt(row, 4),
                String.valueOf(model.getValueAt(row, 6)));
    }


    private Order showForm(String title, Order old) {
        JTextField tableField = new JTextField(old == null ? "" : String.valueOf(old.getTableNumber()), 20);
        JTextField dishField = new JTextField(old == null ? "" : old.getDishName());
        JTextField quantityField = new JTextField(old == null ? "1" : String.valueOf(old.getQuantity()));
        JTextField priceField = new JTextField(old == null ? "" : String.valueOf(old.getPrice()));
        JComboBox<String> statusBox = new JComboBox<>(new String[]{Order.OPEN, Order.PAID});
        if (old != null) statusBox.setSelectedItem(old.getStatus());
        for (JTextField f : new JTextField[]{tableField, dishField, quantityField, priceField}) AppStyle.styleTextField(f);
        AppStyle.styleComboBox(statusBox);

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 6));
        form.setBackground(AppStyle.CARD);
        form.add(label("Үстел нөмірі:"));
        form.add(tableField);
        form.add(label("Тағам атауы:"));
        form.add(dishField);
        form.add(label("Саны:"));
        form.add(quantityField);
        form.add(label("Бағасы (₸):"));
        form.add(priceField);
        form.add(label("Күйі:"));
        form.add(statusBox);

        while (true) {
            int result = JOptionPane.showConfirmDialog(parent, form, title,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) return null;
            try {
                if (dishField.getText().isBlank()) throw new IllegalArgumentException("Тағам атауын енгізіңіз");
                int tableNumber = Integer.parseInt(tableField.getText().trim());
                int quantity = Integer.parseInt(quantityField.getText().trim());
                int price = Integer.parseInt(priceField.getText().trim());
                if (tableNumber <= 0) throw new IllegalArgumentException("Үстел нөмірі 0-ден үлкен болуы керек");
                if (quantity <= 0) throw new IllegalArgumentException("Саны 0-ден үлкен болуы керек");
                if (price < 0) throw new IllegalArgumentException("Баға теріс болмауы керек");
                return new Order(tableNumber, dishField.getText().trim(), quantity, price,
                        (String) statusBox.getSelectedItem());
            } catch (NumberFormatException e) {
                showError("Үстел, саны және баға бүтін сан болуы керек");
            } catch (IllegalArgumentException e) {
                showError(e.getMessage());
            }
        }
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        AppStyle.styleLabel(l);
        return l;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(parent, message, "Қате", JOptionPane.ERROR_MESSAGE);
    }
}
