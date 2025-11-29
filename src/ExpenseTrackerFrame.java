import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ExpenseTrackerFrame extends JFrame {

    private ArrayList<Expense> expenses = new ArrayList<>();

    private JComboBox<String> categoryBox;
    private JTextField amountField;
    private JTextArea displayArea;
    private JLabel totalLabel;

    public ExpenseTrackerFrame() {
        setTitle("Expense Tracker");
        setSize(500, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        expenses = ExpenseStorage.load();

        JLabel title = new JLabel("Expense Tracker");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(150, 10, 300, 40);
        add(title);

        categoryBox = new JComboBox<>(new String[]{"Food", "Travel", "Shopping", "Others"});
        categoryBox.setBounds(30, 70, 150, 30);
        add(categoryBox);

        amountField = new JTextField();
        amountField.setBounds(200, 70, 150, 30);
        add(amountField);

        JButton addBtn = new JButton("Add Expense");
        addBtn.setBounds(360, 70, 120, 30);
        add(addBtn);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane pane = new JScrollPane(displayArea);
        pane.setBounds(30, 120, 430, 280);
        add(pane);

        totalLabel = new JLabel("Total: ₹0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setBounds(30, 410, 300, 30);
        add(totalLabel);

        JButton saveBtn = new JButton("Save");
        saveBtn.setBounds(360, 410, 100, 30);
        add(saveBtn);

        JButton pieBtn = new JButton("Show Pie Chart");
        pieBtn.setBounds(180, 460, 150, 35);
        add(pieBtn);

        updateDisplay();

        addBtn.addActionListener(e -> addExpense());
        saveBtn.addActionListener(e -> saveExpenses());
        pieBtn.addActionListener(e -> new PieChart(expenses));

        setVisible(true);
    }

    private void addExpense() {
        try {
            String category = categoryBox.getSelectedItem().toString();
            double amount = Double.parseDouble(amountField.getText());

            expenses.add(new Expense(category, amount));
            amountField.setText("");

            updateDisplay();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid amount!");
        }
    }

    private void updateDisplay() {
        displayArea.setText("");
        double total = 0;

        for (Expense e : expenses) {
            displayArea.append(e.getCategory() + " - ₹" + e.getAmount() + "\n");
            total += e.getAmount();
        }

        totalLabel.setText("Total: ₹" + total);
    }

    private void saveExpenses() {
        ExpenseStorage.save(expenses);
        JOptionPane.showMessageDialog(this, "Expenses Saved!");
    }
}