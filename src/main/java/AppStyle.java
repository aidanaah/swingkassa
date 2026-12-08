import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class AppStyle {

    public static final Color BACKGROUND = new Color(0xF4F6FA);   // негізгі фон
    public static final Color PRIMARY = new Color(0x2F6FED);      // негізгі түс
    public static final Color PRIMARY_DARK = new Color(0x1F55C4); // батырманы басқандағы түс
    public static final Color DANGER = new Color(0xDC2626);       // жою батырмасы
    public static final Color TEXT = new Color(0x1F2937);         // мәтін түсі
    public static final Color TEXT_MUTED = new Color(0x6B7280);
    public static final Color SIDEBAR = new Color(0x1E293B);      // бүйірлік мәзір түсі
    public static final Color SIDEBAR_HOVER = new Color(0x334155);
    public static final Color SIDEBAR_TEXT = Color.WHITE;
    public static final Color CARD = Color.WHITE;
    public static final Color BORDER = new Color(0xD1D5DB);
    public static final Color TABLE_ALT = new Color(0xF3F6FB);
    public static final Color TABLE_SELECTION = new Color(0xDBE7FF);

    public static final String FONT_FAMILY = "Segoe UI";
    public static final Font FONT_BASE = new Font(FONT_FAMILY, Font.PLAIN, 14);
    public static final Font FONT_BOLD = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_TITLE = new Font(FONT_FAMILY, Font.BOLD, 22);
    public static final Font FONT_SIDEBAR = new Font(FONT_FAMILY, Font.PLAIN, 15);

    private AppStyle() {
    }


    public static void install() {
        UIManager.put("OptionPane.background", CARD);
        UIManager.put("Panel.background", CARD);
        UIManager.put("OptionPane.messageFont", FONT_BASE);
        UIManager.put("OptionPane.buttonFont", FONT_BASE);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Button.font", FONT_BASE);
        UIManager.put("Label.font", FONT_BASE);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("TabbedPane.selected", CARD);
        UIManager.put("TabbedPane.contentAreaColor", CARD);
        UIManager.put("TabbedPane.focus", CARD);
        UIManager.put("TabbedPane.borderHightlightColor", BORDER);
        UIManager.put("TabbedPane.darkShadow", BORDER);
        UIManager.put("TabbedPane.light", BORDER);
        UIManager.put("TabbedPane.shadow", BORDER);
    }

    public static void stylePage(JPanel panel) {
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    public static void styleCard(JPanel panel) {
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
    }

    public static void styleSidebar(JPanel panel) {
        panel.setBackground(SIDEBAR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 12, 20, 12));
    }

    public static void styleTitle(JLabel label) {
        label.setFont(FONT_TITLE);
        label.setForeground(TEXT);
    }

    public static void styleTotalLabel(JLabel label) {
        label.setFont(FONT_TITLE.deriveFont(18f));
        label.setForeground(PRIMARY);
    }

    public static void styleLabel(JLabel label) {
        label.setFont(FONT_BOLD);
        label.setForeground(TEXT);
    }

    public static void styleButton(JButton b) {
        paintButton(b, PRIMARY, PRIMARY_DARK, Color.WHITE);
    }

    public static void styleDangerButton(JButton b) {
        paintButton(b, DANGER, new Color(0xB91C1C), Color.WHITE);
    }

    public static void styleSuccessButton(JButton b) {
        paintButton(b, new Color(0x16A34A), new Color(0x15803D), Color.WHITE);
    }

    public static void styleSecondaryButton(JButton b) {
        paintButton(b, new Color(0xE5E7EB), new Color(0xD1D5DB), TEXT);
    }


    public static void styleSidebarButton(JButton b) {
        b.setFont(FONT_SIDEBAR);
        b.setForeground(SIDEBAR_TEXT);
        b.setBackground(SIDEBAR);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                b.setBackground(SIDEBAR_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                b.setBackground(SIDEBAR);
            }
        });
    }

    private static void paintButton(JButton b, Color normal, Color pressed, Color text) {
        b.setFont(FONT_BOLD);
        b.setForeground(text);
        b.setBackground(normal);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(9, 20, 9, 20));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                b.setBackground(pressed);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                b.setBackground(normal);
            }
        });
    }


    public static void styleTable(JTable table) {
        table.setFont(FONT_BASE);
        table.setForeground(TEXT);
        table.setRowHeight(32);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);
        table.setSelectionBackground(TABLE_SELECTION);
        table.setSelectionForeground(TEXT);
        table.setFillsViewportHeight(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean selected,
                                                           boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, value, selected, false, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                setForeground(TEXT);
                setBackground(selected ? TABLE_SELECTION : (row % 2 == 0 ? CARD : TABLE_ALT));
                return this;
            }
        });

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 36));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean selected,
                                                           boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, value, false, false, row, col);
                setFont(FONT_BOLD);
                setBackground(SIDEBAR);
                setForeground(Color.WHITE);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                setHorizontalAlignment(SwingConstants.LEFT);
                return this;
            }
        });
    }


    public static void styleTextField(JTextField field) {
        field.setFont(FONT_BASE);
        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);
        field.setCaretColor(PRIMARY);
        field.setBorder(inputBorder());
    }

    public static void styleTextArea(JTextArea area) {
        area.setFont(FONT_BASE);
        area.setForeground(TEXT);
        area.setBackground(Color.WHITE);
        area.setCaretColor(PRIMARY);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setMargin(new Insets(8, 10, 8, 10));
    }


    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(FONT_BASE);
        combo.setForeground(TEXT);
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createLineBorder(BORDER));
        combo.setPreferredSize(new Dimension(220, 34));
        combo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void styleCheckBox(JCheckBox box) {
        box.setFont(FONT_BASE);
        box.setForeground(TEXT);
        box.setOpaque(false);
        box.setFocusPainted(false);
        box.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void styleRadioButton(JRadioButton radio) {
        radio.setFont(FONT_BASE);
        radio.setForeground(TEXT);
        radio.setOpaque(false);
        radio.setFocusPainted(false);
        radio.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }


    public static void styleSpinner(JSpinner spinner) {
        spinner.setFont(FONT_BASE);
        spinner.setBorder(BorderFactory.createLineBorder(BORDER));
        spinner.setPreferredSize(new Dimension(120, 34));
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor def) {
            JTextField tf = def.getTextField();
            tf.setFont(FONT_BASE);
            tf.setForeground(TEXT);
            tf.setBackground(Color.WHITE);
            tf.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
        }
    }

    public static void styleProgressBar(JProgressBar bar) {
        bar.setFont(FONT_BOLD);
        bar.setForeground(PRIMARY);
        bar.setBackground(new Color(0xE5E7EB));
        bar.setBorder(BorderFactory.createEmptyBorder());
        bar.setStringPainted(true);
        bar.setPreferredSize(new Dimension(300, 24));
    }


    public static void styleTabbedPane(JTabbedPane tabs) {
        tabs.setFont(FONT_BOLD);
        tabs.setForeground(TEXT);
        tabs.setBackground(BACKGROUND);
        tabs.setBorder(BorderFactory.createEmptyBorder());
    }

    public static void styleScrollPane(JScrollPane scroll) {
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
    }


    private static Border inputBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(6, 10, 6, 10));
    }
}
