import java.util.ArrayList;

public class Bank {

    private ArrayList<BankAccount> accounts = new ArrayList<>();

    // Create account
    public void addAccount(BankAccount account) {
        for(BankAccount existing : accounts){
            if(existing.getAccountNumber() == account.getAccountNumber()){
                System.out.println("Account already exists !");
                return;
            }
        }
        accounts.add(account);
        System.out.println("Account created succesfully.");
    }

    // Display all accounts
    public void displayAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (BankAccount account : accounts) {
            account.displayDetails();
            System.out.println("--------------------");
        }
    }
    public BankAccount findAccount(int accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
            return account;
        }
    }
    return null;
    }
    public void deleteAccount(int accountNumber){
        BankAccount account = findAccount(accountNumber);
        if(account != null){
            accounts.remove(account);
            System.out.println("Account deleted successfully.");
        } else{
            System.out.println("Account not found !\n");
        }
    }
    public void updateAccount(int accountNumber , String newName){
        BankAccount account = findAccount(accountNumber);
        if (account != null){
            account.updateName(newName);
            
        }else{
            System.out.println("Account not found !\n");
        }
    }
    
}
