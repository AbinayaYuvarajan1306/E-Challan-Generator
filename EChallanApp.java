import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class EChallanApp extends JFrame {

    private JTextField vehicleField, driverField;
    private JComboBox<String> violationBox;
    private JComboBox<String> statusBox;
    private JTextArea historyArea;

    private ArrayList<String> historyList = new ArrayList<>();

    public EChallanApp() {

        setTitle("E-Challan Generator & Traffic Violation Tracker");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel();
        main.setLayout(new BorderLayout());
        main.setBackground(new Color(200, 220, 245));
        main.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(main);

        JLabel title = new JLabel("E-Challan Generator", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setOpaque(true);
        title.setBackground(new Color(15, 50, 120));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(100, 70));
        title.setBorder(new EmptyBorder(10, 0, 10, 0));
        main.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(5, 2, 15, 15));
        center.setBackground(new Color(200, 220, 245));
        center.setBorder(new EmptyBorder(20, 20, 20, 20));
        main.add(center, BorderLayout.CENTER);

        center.add(new JLabel("Vehicle Number:"));
        vehicleField = new JTextField();
        center.add(vehicleField);

        center.add(new JLabel("Driver Name:"));
        driverField = new JTextField();
        center.add(driverField);

        center.add(new JLabel("Violation Type:"));
        String[] violations = {
                "Over Speeding",
                "Signal Jump",
                "No Helmet",
                "Wrong Parking",
                "Driving Without License",
                "Using Mobile While Driving"
        };
        violationBox = new JComboBox<>(violations);
        center.add(violationBox);

        center.add(new JLabel("Challan Status:"));
        String[] statusList = {"PAID", "UNPAID"};
        statusBox = new JComboBox<>(statusList);
        center.add(statusBox);

        JButton generateBtn = roundedButton("Generate Challan");
        JButton clearBtn = roundedButton("Clear");
        JButton showHistoryBtn = roundedButton("Show History");

        JPanel bottomButtons = new JPanel();
        bottomButtons.setBackground(new Color(200, 220, 245));
        bottomButtons.add(generateBtn);
        bottomButtons.add(clearBtn);
        bottomButtons.add(showHistoryBtn);
        main.add(bottomButtons, BorderLayout.SOUTH);

        historyArea = new JTextArea();
        historyArea.setEditable(false);

        generateBtn.addActionListener(e -> generateChallan());
        clearBtn.addActionListener(e -> clearFields());
        showHistoryBtn.addActionListener(e -> showHistory());
    }

    private JButton roundedButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(15, 50, 120));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(170, 45));
        return btn;
    }

    private int getFineAmount(String violation) {
        switch (violation) {
            case "Over Speeding": return 1000;
            case "Signal Jump": return 1500;
            case "No Helmet": return 500;
            case "Wrong Parking": return 700;
            case "Driving Without License": return 5000;
            case "Using Mobile While Driving": return 2000;
            default: return 0;
        }
    }

    private void generateChallan() {
        String vehicle = vehicleField.getText();
        String driver = driverField.getText();
        String violation = (String) violationBox.getSelectedItem();
        String status = (String) statusBox.getSelectedItem();

        if (vehicle.isEmpty() || driver.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        int fineAmount = getFineAmount(violation);

        String record = "Vehicle: " + vehicle +
                " | Driver: " + driver +
                " | Violation: " + violation +
                " | Fine: ₹" + fineAmount +
                " | Status: " + status;

        historyList.add(record);
        JOptionPane.showMessageDialog(this, "Challan Generated Successfully!\nFine Amount: ₹" + fineAmount);
    }

    private void clearFields() {
        vehicleField.setText("");
        driverField.setText("");
        violationBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);
    }

    private void showHistory() {
        if (historyList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No history found!");
            return;
        }

        historyArea.setText("");

        for (String entry : historyList) {
            historyArea.append(entry + "\n");
        }

        JOptionPane.showMessageDialog(this, new JScrollPane(historyArea),
                "Violation History", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EChallanApp().setVisible(true));
    }
}

