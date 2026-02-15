package model;

// has income, with amount and month

public class Income {

    private int amount;
    private String month;

    //EFFECTS: creates an instance of income with given amount & month
    public Income(int amount, String month) {
        this.amount = amount;
        this.month = month;
    }

    public int getAmount() {
        return amount;
    }

    public String getMonth() {
        return month;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setMonth(String month) {
        this.month = month;
    }

}

