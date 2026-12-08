import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class Dashboard extends JFrame {
    private static final String ORDERS = "orders";
    private static final String COMPONENTS = "components";

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Үстел", "Тағам", "Саны", "Бағасы, ₸", "Сомасы, ₸", "Күйі"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private final JLabel totalLabel = new JLabel("Төлеуге: 0 ₸");
    private final Controller controller = new Controller(new DAO(), table, model, totalLabel, this);
    private final CardLayout cards = new CardLayout();
    private final JPanel center = new JPanel(cards);

    public Dashboard() {
        setTitle("Официант кассасы");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);

        center.add(buildOrdersPage(), ORDERS);
        center.add(new ComponentsPanel(), COMPONENTS);
        add(center, BorderLayout.CENTER);

        controller.load();
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        AppStyle.styleSidebar(sidebar);
        sidebar.setPreferredSize(new Dimension(220, 0));

        JLabel logo = new JLabel("Официант кассасы");
        logo.setFont(AppStyle.FONT_TITLE.deriveFont(18f));
        logo.setForeground(AppStyle.SIDEBAR_TEXT);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 14, 25, 0));

        JButton ordersBtn = new JButton("Тапсырыстар");
        JButton componentsBtn = new JButton("Компоненттер");
        JButton exitBtn = new JButton("Шығу");
        AppStyle.styleSidebarButton(ordersBtn);
        AppStyle.styleSidebarButton(componentsBtn);
        AppStyle.styleSidebarButton(exitBtn);

        ordersBtn.addActionListener(e -> {
            controller.load();
            cards.show(center, ORDERS);
        });
        componentsBtn.addActionListener(e -> cards.show(center, COMPONENTS));
        exitBtn.addActionListener(e -> System.exit(0));

        sidebar.add(logo);
        sidebar.add(ordersBtn);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(componentsBtn);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(exitBtn);
        return sidebar;
    }

    private JPanel buildOrdersPage() {
        JPanel page = new JPanel(new BorderLayout(0, 15));
        AppStyle.stylePage(page);

        JLabel title = new JLabel("Тапсырыстар");
        AppStyle.styleTitle(title);
        page.add(title, BorderLayout.NORTH);

        AppStyle.styleTable(table);
        JScrollPane scroll = new JScrollPane(table);
        AppStyle.styleScrollPane(scroll);

        JPanel card = new JPanel(new BorderLayout(0, 12));
        AppStyle.styleCard(card);
        card.add(scroll, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setOpaque(false);
        JButton addBtn = new JButton("Қосу");
        JButton editBtn = new JButton("Өзгерту");
        JButton deleteBtn = new JButton("Жою");
        JButton payBtn = new JButton("Төлеу");
        JButton refreshBtn = new JButton("Жаңарту");
        AppStyle.styleButton(addBtn);
        AppStyle.styleButton(editBtn);
        AppStyle.styleDangerButton(deleteBtn);
        AppStyle.styleSuccessButton(payBtn);
        AppStyle.styleSecondaryButton(refreshBtn);
        buttons.add(addBtn);
        buttons.add(editBtn);
        buttons.add(deleteBtn);
        buttons.add(payBtn);
        buttons.add(refreshBtn);

        AppStyle.styleTotalLabel(totalLabel);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(buttons, BorderLayout.WEST);
        bottom.add(totalLabel, BorderLayout.EAST);
        card.add(bottom, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> controller.add());
        editBtn.addActionListener(e -> controller.edit());
        deleteBtn.addActionListener(e -> controller.delete());
        payBtn.addActionListener(e -> controller.pay());
        refreshBtn.addActionListener(e -> controller.load());

        page.add(card, BorderLayout.CENTER);
        return page;
    }
}
