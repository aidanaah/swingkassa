import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ComponentsPanel extends JPanel {
    private final JComboBox<String> paymentBox = new JComboBox<>(
            new String[]{"Таңдаңыз...", "Қолма-қол", "Карта", "Kaspi"});
    private final JCheckBox printCheck = new JCheckBox("Чекті басып шығару");
    private final JCheckBox smsCheck = new JCheckBox("SMS чек");
    private final JCheckBox splitCheck = new JCheckBox("Шотты бөлу");
    private final JRadioButton tip0Radio = new JRadioButton("0%");
    private final JRadioButton tip5Radio = new JRadioButton("5%");
    private final JRadioButton tip10Radio = new JRadioButton("10%");
    private final ButtonGroup tipGroup = new ButtonGroup();
    private final JSpinner guestsSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));
    private final JTextArea noteArea = new JTextArea(5, 30);
    private final JProgressBar progressBar = new JProgressBar(0, 100);
    private final JTabbedPane tabs = new JTabbedPane();
    private final JButton submitButton = new JButton("Submit");

    public ComponentsPanel() {
        setLayout(new BorderLayout(0, 15));
        AppStyle.stylePage(this);

        JLabel title = new JLabel("Компоненттер: төлем параметрлері");
        AppStyle.styleTitle(title);
        add(title, BorderLayout.NORTH);

        tipGroup.add(tip0Radio);
        tipGroup.add(tip5Radio);
        tipGroup.add(tip10Radio);

        AppStyle.styleComboBox(paymentBox);
        for (JCheckBox c : new JCheckBox[]{printCheck, smsCheck, splitCheck}) AppStyle.styleCheckBox(c);
        for (JRadioButton r : new JRadioButton[]{tip0Radio, tip5Radio, tip10Radio}) AppStyle.styleRadioButton(r);
        AppStyle.styleSpinner(guestsSpinner);
        AppStyle.styleTextArea(noteArea);
        AppStyle.styleProgressBar(progressBar);
        AppStyle.styleTabbedPane(tabs);
        AppStyle.styleButton(submitButton);

        tabs.addTab("Төлем", buildPaymentTab());
        tabs.addTab("Қосымша", buildExtraTab());

        JPanel card = new JPanel(new BorderLayout(0, 15));
        AppStyle.styleCard(card);
        card.add(tabs, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(15, 0));
        bottom.setOpaque(false);
        JPanel progressBox = new JPanel(new BorderLayout(0, 4));
        progressBox.setOpaque(false);
        JLabel progressLabel = new JLabel("Форманың толу дәрежесі:");
        AppStyle.styleLabel(progressLabel);
        progressBox.add(progressLabel, BorderLayout.NORTH);
        progressBox.add(progressBar, BorderLayout.CENTER);
        bottom.add(progressBox, BorderLayout.CENTER);
        bottom.add(submitButton, BorderLayout.EAST);
        card.add(bottom, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);

        addProgressListeners();
        updateProgress();
        submitButton.addActionListener(e -> showSubmittedData());
    }

    private JPanel buildPaymentTab() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(AppStyle.CARD);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0; g.gridy = 0;
        p.add(styledLabel("Төлем түрі:"), g);
        g.gridx = 1;
        p.add(paymentBox, g);

        g.gridx = 0; g.gridy = 1;
        p.add(styledLabel("Чек:"), g);
        g.gridx = 1;
        p.add(row(printCheck, smsCheck, splitCheck), g);

        g.gridx = 0; g.gridy = 2;
        p.add(styledLabel("Шайлық:"), g);
        g.gridx = 1;
        p.add(row(tip0Radio, tip5Radio, tip10Radio), g);

        g.gridx = 2; g.gridy = 3; g.weightx = 1; g.weighty = 1;
        p.add(Box.createGlue(), g);
        return p;
    }

    private JPanel buildExtraTab() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(AppStyle.CARD);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.anchor = GridBagConstraints.NORTHWEST;

        g.gridx = 0; g.gridy = 0;
        p.add(styledLabel("Қонақтар саны:"), g);
        g.gridx = 1;
        p.add(guestsSpinner, g);

        g.gridx = 0; g.gridy = 1;
        p.add(styledLabel("Ескерту:"), g);
        g.gridx = 1; g.fill = GridBagConstraints.BOTH; g.weightx = 1; g.weighty = 1;
        JScrollPane scroll = new JScrollPane(noteArea);
        AppStyle.styleScrollPane(scroll);
        p.add(scroll, g);
        return p;
    }

    private JPanel row(JComponent... items) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        p.setOpaque(false);
        for (JComponent c : items) p.add(c);
        return p;
    }

    private JLabel styledLabel(String text) {
        JLabel l = new JLabel(text);
        AppStyle.styleLabel(l);
        return l;
    }


    private void addProgressListeners() {
        paymentBox.addActionListener(e -> updateProgress());
        printCheck.addActionListener(e -> updateProgress());
        smsCheck.addActionListener(e -> updateProgress());
        splitCheck.addActionListener(e -> updateProgress());
        tip0Radio.addActionListener(e -> updateProgress());
        tip5Radio.addActionListener(e -> updateProgress());
        tip10Radio.addActionListener(e -> updateProgress());
        guestsSpinner.addChangeListener(e -> updateProgress());
        noteArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateProgress(); }
            public void removeUpdate(DocumentEvent e) { updateProgress(); }
            public void changedUpdate(DocumentEvent e) { updateProgress(); }
        });
    }

    private void updateProgress() {
        int done = 0;
        if (paymentBox.getSelectedIndex() > 0) done++;
        if (printCheck.isSelected() || smsCheck.isSelected() || splitCheck.isSelected()) done++;
        if (tipGroup.getSelection() != null) done++;
        if ((Integer) guestsSpinner.getValue() > 0) done++;
        if (!noteArea.getText().isBlank()) done++;
        progressBar.setValue(done * 20);
    }

    private void showSubmittedData() {
        List<String> receipt = new ArrayList<>();
        if (printCheck.isSelected()) receipt.add(printCheck.getText());
        if (smsCheck.isSelected()) receipt.add(smsCheck.getText());
        if (splitCheck.isSelected()) receipt.add(splitCheck.getText());

        String tip = "таңдалмаған";
        if (tip0Radio.isSelected()) tip = tip0Radio.getText();
        else if (tip5Radio.isSelected()) tip = tip5Radio.getText();
        else if (tip10Radio.isSelected()) tip = tip10Radio.getText();

        String payment = paymentBox.getSelectedIndex() > 0 ? (String) paymentBox.getSelectedItem() : "таңдалмаған";
        String note = noteArea.getText().isBlank() ? "жоқ" : noteArea.getText().trim();

        String message = "Төлем түрі: " + payment
                + "\nЧек: " + (receipt.isEmpty() ? "таңдалмаған" : String.join(", ", receipt))
                + "\nШайлық: " + tip
                + "\nҚонақтар саны: " + guestsSpinner.getValue()
                + "\nЕскерту: " + note
                + "\nТолу дәрежесі: " + progressBar.getValue() + "%";
        JOptionPane.showMessageDialog(this, message, "Таңдалған деректер", JOptionPane.INFORMATION_MESSAGE);
    }
}
