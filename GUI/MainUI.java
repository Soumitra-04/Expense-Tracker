package GUI;
import Storage.FileHandler;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import model.Expense;
import model.Income;

public class MainUI extends JFrame {
    private JTextArea summaryArea;
    public MainUI() {
        FileHandler.initializeFiles();
        setTitle("Expense Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Income", createIncomePanel());
        tabs.add("Expense", createExpensePanel());
        tabs.add("Summary", createSummaryPanel());

        tabs.addChangeListener(new ChangeListener(){
            @Override
            public void stateChanged(ChangeEvent e){
                if(tabs.getSelectedIndex() == 2 || tabs.getSelectedIndex() == 1){
                    refreshSummary();
                }
            }
        });
        add(tabs);
        setVisible(true);
    }

    private JPanel createIncomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField amountField = new JTextField();
        JTextField labelField = new JTextField();

        JButton addButton = new JButton("Add Income");
        JTextArea historyArea = new JTextArea(5, 30);
        historyArea.setEditable(false);

        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);
        inputPanel.add(new JLabel("Label:"));
        inputPanel.add(labelField);
        inputPanel.add(addButton);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(historyArea), BorderLayout.CENTER);

        // Load last 5 incomes
        String[] lastIncomes = FileHandler.loadLastIncomes();
        StringBuilder sb = new StringBuilder("Last 5 Incomes:\n");
        for (String entry : lastIncomes) {
            if (entry != null) sb.append(entry).append("\n");
        }
        historyArea.setText(sb.toString());

        // Button logic
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){

                try {
                    double amount = Double.parseDouble(amountField.getText());
                    String label = labelField.getText();
                    String date = LocalDate.now().toString();
                    
                    Income income = new Income(amount, label, date);
                    FileHandler.saveIncome(income);
                    double currentBalance = FileHandler.loadBalance();
                    FileHandler.updateBalance(currentBalance + amount);
                    
                    JOptionPane.showMessageDialog(panel, "Income added!");
                    
                    // Refresh the last 5 entries
                    String[] updated = FileHandler.loadLastIncomes();
                    sb.setLength(0);
                    sb.append("Last 5 Incomes:\n");
                    for (String s : updated) {
                        if (s != null) sb.append(s).append("\n");
                    }
                    historyArea.setText(sb.toString());
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "Enter valid amount.");
                }
            }
            });

        return panel;
    }

    private JPanel createExpensePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField amountField = new JTextField();
        JTextField labelField = new JTextField();

        JButton addButton = new JButton("Add Expense");
        JTextArea historyArea = new JTextArea(5, 30);
        historyArea.setEditable(false);

        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);
        inputPanel.add(new JLabel("Label:"));
        inputPanel.add(labelField);
        inputPanel.add(addButton);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(historyArea), BorderLayout.CENTER);

        // Load last 5 expenses
        String[] lastExpenses = FileHandler.loadLastExpenses();
        StringBuilder sb = new StringBuilder("Last 5 Expenses:\n");
        for (String entry : lastExpenses) {
            if (entry != null) 
                sb.append(entry).append("\n");
        }
        historyArea.setText(sb.toString());

        // Button logic
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){

                try {
                    double amount = Double.parseDouble(amountField.getText());
                    String label = labelField.getText();
                    String date = LocalDate.now().toString();
                    
                    Expense expense = new Expense(amount, label, date);
                    FileHandler.saveExpense(expense);
                    double currentBalance = FileHandler.loadBalance();
                    FileHandler.updateBalance(currentBalance - amount); // Fixed the balance update
                    
                    JOptionPane.showMessageDialog(panel, "Expense added!");
                    
                    // Refresh the last 5 entries
                    String[] updated = FileHandler.loadLastExpenses();
                    sb.setLength(0);
                    sb.append("Last 5 Expenses:\n"); // Corrected title
                    for (String s : updated) {
                    if (s != null) sb.append(s).append("\n");
                }
                historyArea.setText(sb.toString());
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Enter valid amount.");
            }
        }
        });
        
        return panel;
    }
    
    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        summaryArea = new JTextArea();
        summaryArea.setEditable(false);

        StringBuilder summary = new StringBuilder();
        summary.append("Current Balance: ₹").append(FileHandler.loadBalance()).append("\n\n");

        summary.append("Last 5 Incomes:\n");
        for (String s : FileHandler.loadLastIncomes()) {
            if (s != null) summary.append(s).append("\n");
        }

        summary.append("\nLast 5 Expenses:\n");
        for (String s : FileHandler.loadLastExpenses()) {
            if (s != null) summary.append(s).append("\n");
        }

        summaryArea.setText(summary.toString());
        panel.add(new JScrollPane(summaryArea), BorderLayout.CENTER);
        return panel;
    }

    private void refreshSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Current Balance: ₹").append(FileHandler.loadBalance()).append("\n\n");
    
        summary.append("Last 5 Incomes:\n");
        for (String s : FileHandler.loadLastIncomes()) {
            if (s != null) summary.append(s).append("\n");
        }
    
        summary.append("\nLast 5 Expenses:\n");
        for (String s : FileHandler.loadLastExpenses()) {
            if (s != null) summary.append(s).append("\n");
        }
    
        summaryArea.setText(summary.toString());
    }
    

    public static void main(String[] args) {
       MainUI mui = new MainUI();
    }
}