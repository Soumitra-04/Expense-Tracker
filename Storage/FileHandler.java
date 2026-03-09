package Storage;

import java.io.*;
import model.Expense;
import model.Income;

public class FileHandler {
    private static final String INCOME_FILE = "Income.txt";
    private static final String EXPENSE_FILE = "Expense.txt";
    private static final String BALANCE_FILE = "CurrentBalance.txt";


    public static void initializeFiles() {
        createFileIfNotExists(INCOME_FILE);
        createFileIfNotExists(EXPENSE_FILE);
        createFileIfNotExists(BALANCE_FILE);
    }

    private static void createFileIfNotExists(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    System.out.println(fileName + " created successfully.");

                    if (fileName.equals(BALANCE_FILE)) {
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                            writer.write("0.0");
                        } catch (IOException e) {
                            System.out.println("Error initializing balance file: " + e.getMessage());
                        }
                    }
                }
            }
            catch (IOException e) {
                System.out.println("Error creating file " + fileName + ": " + e.getMessage());
            }
        }
    }

    public static void saveIncome(Income income) {
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(INCOME_FILE, true))) {
            writer.write(income.getAmount() + "," + income.getLabel() + "," + income.getDate());
            writer.newLine();
        }
        catch(IOException e) {
            System.out.println("Error saving income: " + e.getMessage());
        }
    }

    public static void saveExpense(Expense expense) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EXPENSE_FILE, true))) {
            writer.write(expense.getAmount() + "," + expense.getLabel() + "," + expense.getDate());
            writer.newLine();
        } 
        catch (IOException e) {
            System.out.println("Error saving expense: " + e.getMessage());
        }
    }

    public static double loadBalance() {
        try (BufferedReader reader = new BufferedReader(new FileReader(BALANCE_FILE))) {
            String line = reader.readLine();
            return line != null ? Double.parseDouble(line) : 0.0;
        } 
        catch (IOException e){
            System.out.println("Error reading balance: " + e.getMessage());
            return 0.0;
        }
    }

    public static void updateBalance(double newBalance) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BALANCE_FILE))) {
            writer.write(Double.toString(newBalance));
        } 
        catch (IOException e) {
            System.out.println("Error updating balance: " + e.getMessage());
        }
    }

    public static String[] loadLastIncomes() {
        String[] lastIncomes = new String[5];  // To hold the last 5 incomes' data
        int count = 0;
    
        try (BufferedReader reader = new BufferedReader(new FileReader(INCOME_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (count < 5) {
                    lastIncomes[count] = line;  // Store the income
                    count++;
                } else {
                    // Shift array to make room for the new income
                    for (int i = 1; i < 5; i++) {
                        lastIncomes[i - 1] = lastIncomes[i];
                    }
                    lastIncomes[4] = line;  // Add new income to the last position
                }
            }
        }
        catch (IOException e) {
            System.out.println("Error reading incomes: " + e.getMessage());
        }
        
        return lastIncomes;
    }
    public static String[] loadLastExpenses() {
        String[] lastExpenses = new String[5];  // To hold the last 5 expenses' data
        int count = 0;
    
        try (BufferedReader reader = new BufferedReader(new FileReader(EXPENSE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (count < 5) {
                    lastExpenses[count] = line;  // Store the expense
                    count++;
                } else {
                    // Shift array to make room for the new expense
                    for (int i = 1; i < 5; i++) {
                        lastExpenses[i - 1] = lastExpenses[i];
                    }
                    lastExpenses[4] = line;  // Add new expense to the last position
                }
            }
        }
        catch (IOException e) {
            System.out.println("Error reading Expenses: " + e.getMessage());
        }
        
        return lastExpenses;
    }
}