package model;

public abstract class Transaction {
    protected double amount;
    protected String label;
    protected String date;

    public Transaction(double amount, String label, String date) {
        this.amount = amount;
        this.label = label;
        this.date = date;
    }

    public double getAmount() {
        return amount; 
        }
    public String getLabel() { 
        return label; 
    }
    public String getDate() { 
        return date; 
    }
}