package model;

public class Expense extends Transaction{
    public Expense(double amount,String label,String date){
        super(amount,label,date);
    }

    @Override
    public double getAmount() { 
       return super.getAmount();
    }

    @Override
    public String getLabel() {
        return super.getLabel(); 
    }

    @Override
    public String getDate() { 
        return super.getDate(); 
    }
}
