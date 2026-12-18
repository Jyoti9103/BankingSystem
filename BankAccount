import java.util.ArrayList;
public class BankAccount {

    private ArrayList<String> transactions = new ArrayList<>();
    private int accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        if(balance>=0){
            this.balance = balance;
        }else{
            this.balance = 0;
        }
    }

    // Display account details
    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }

    public void deposit(double amount) {

    if (amount > 0) {
        balance += amount;
        transactions.add("Deposited: Rs."+amount);
        
        System.out.println("Amount deposited successfully!");
    } else {
        System.out.println("Invalid amount!");
    }
}

public void withdraw(double amount) {

    if (amount <= 0) {
        System.out.println("Invalid amount!");
    }
    else if (amount > balance) {
        System.out.println("Insufficient balance!");
    }
    else {
        balance -= amount;
        transactions.add("withdrawn Rs."+amount);
        System.out.println("Amount withdrawn successfully!");
    }
    }

    public void checkBalance() {
    System.out.println("Current Balance: " + balance);
    }

    public int getAccountNumber(){
        return accountNumber;
    }
    
    public void showTransactionHistory(){
        System.out.println("\n=====TRANSACTION HISTORY=====");

        if(transactions.isEmpty()){
            System.out.println("No transactions found!");
            return;
        }
        for (String transaction : transactions){
            System.out.println(transaction);
        }
    }
    public void updateName(String newName){
        accountHolder = newName;
        System.out.println("Accounts Details updated successfully.");
    }
}
