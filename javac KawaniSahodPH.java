import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class KawaniSahodPH extends JFrame {
    private JTextField grossField, gsisField, philField, pagibigField, otherField;
    private JTextArea resultArea;
    private final DecimalFormat peso = new DecimalFormat("₱ #,##0.00");

    public KawaniSahodPH() {
        setTitle("KawaniSahod PH - Gov Tax Companion");
        setSize(480, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel("KawaniSahod PH - Salary & Tax Tracker", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        
        formPanel.add(new JLabel("Annual Gross Income:"), gbc);
        gbc.gridx = 1;
        grossField = new JTextField("600000", 15);
        formPanel.add(grossField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("GSIS Contribution:"), gbc);
        gbc.gridx = 1;
        gsisField = new JTextField("50000", 15);
        formPanel.add(gsisField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("PhilHealth:"), gbc);
        gbc.gridx = 1;
        philField = new JTextField("12000", 15);
        formPanel.add(philField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Pag-IBIG Fund:"), gbc);
        gbc.gridx = 1;
        pagibigField = new JTextField("5000", 15);
        formPanel.add(pagibigField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Other Non-Taxable:"), gbc);
        gbc.gridx = 1;
        otherField = new JTextField("0", 15);
        formPanel.add(otherField, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JButton computeBtn = new JButton("COMPUTE NET PAY");
        computeBtn.setBackground(new Color(11, 94, 215));
        computeBtn.setForeground(Color.WHITE);
        computeBtn.setFont(new Font("Arial", Font.BOLD, 12));
        computeBtn.addActionListener(e -> computeTax());
        formPanel.add(computeBtn, gbc);

        gbc.gridy = 6;
        JButton clearBtn = new JButton("CLEAR");
        clearBtn.addActionListener(e -> clearFields());
        formPanel.add(clearBtn, gbc);

        add(formPanel, BorderLayout.CENTER);

        resultArea = new JTextArea(10, 30);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        resultArea.setText("Result will appear here...");
        resultArea.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(new JScrollPane(resultArea), BorderLayout.SOUTH);

        setVisible(true);
    }

    private double getTax(double taxable) {
        if (taxable <= 250000) return 0;
        if (taxable <= 400000) return (taxable - 250000) * 0.15;
        if (taxable <= 800000) return 22500 + (taxable - 400000) * 0.20;
        if (taxable <= 2000000) return 102500 + (taxable - 800000) * 0.25;
        if (taxable <= 8000000) return 402500 + (taxable - 2000000) * 0.30;
        return 2202500 + (taxable - 8000000) * 0.35;
    }

    private double parseDoubleSafe(JTextField field) {
        String txt = field.getText().trim();
        if (txt.isEmpty()) return 0;
        return Double.parseDouble(txt);
    }

    private void computeTax() {
        try {
            double gross = parseDoubleSafe(grossField);
            double gsis = parseDoubleSafe(gsisField);
            double phil = parseDoubleSafe(philField);
            double pag = parseDoubleSafe(pagibigField);
            double other = parseDoubleSafe(otherField);

            double taxable = gross - (gsis + phil + pag + other);
            if (taxable < 0) taxable = 0;

            double annualTax = getTax(taxable);
            double monthlyTax = annualTax / 12.0;
            double netAnnual = gross - annualTax;
            double netMonthly = netAnnual / 12.0;

            String out = ""
                + "Taxable Income : " + peso.format(taxable) + "\n"
                + "Annual Tax Due : " + peso.format(annualTax) + "\n"
                + "Monthly Tax    : " + peso.format(monthlyTax) + "\n"
                + "--------------------------------\n"
                + "Net Annual Pay : " + peso.format(netAnnual) + "\n"
                + "Net Monthly Pay: " + peso.format(netMonthly);

            resultArea.setText(out);
        } catch (NumberFormatException ex) {
            resultArea.setText("ERROR: Please enter valid numbers only.\nExample: 600000 not 600,000");
        }
    }

    private void clearFields() {
        grossField.setText("");
        gsisField.setText("");
        philField.setText("");
        pagibigField.setText("");
        otherField.setText("");
        resultArea.setText("Result will appear here...");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KawaniSahodPH());
    }
}