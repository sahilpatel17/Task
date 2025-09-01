public class Transaction {
    private String cardNumber;
    private double amount;
    private double balance;

    public Transaction(String cardNumber, double amount, double balance){
        this.cardNumber = cardNumber;
        this.amount = amount;
        this.balance = balance;
    }

    public String getCardNumber(){
     return cardNumber;
    }

    public double getAmount(){
        return amount;
    }

    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
}


