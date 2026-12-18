import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Exit");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check balance");
            System.out.println("7. Transactions History");
            System.out.println("8. Search Account");
            System.out.println("9. Delete Account");
            System.out.println("10. Update Account Details");


            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount account = new BankAccount(accNo, name, balance);

                    bank.addAccount(account);
                    break;

                case 2:
                    bank.displayAccounts();
                    break;

                case 3:
                    System.out.println("Thank you for using our banking system!\n");
                    sc.close();
                    return;
                case 4:
                    System.out.print("Enter Account Number: ");
                    int depositId = sc.nextInt();
                    
                    BankAccount depositAccount = bank.findAccount(depositId);
                    
                    if(depositAccount != null){
                        System.out.print("Enter amount to deposit: ");
                        double amount = sc.nextDouble();

                        depositAccount.deposit(amount);
                    }else{
                        System.out.println("Account not found!\n");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int withdrawId = sc.nextInt();

                    BankAccount withdrawAccount = bank.findAccount(withdrawId);
                    if(withdrawAccount != null){
                        System.out.print("Enter amount to Withdraw: ");
                        double amount = sc.nextDouble();
                        withdrawAccount.withdraw(amount);
                    }else{
                        System.out.println("Acount not found!\n");
                    }
                    break;
                case 6:
                    System.out.print("Enter Account Number: ");
                    int checkId = sc.nextInt();
                    
                    BankAccount checkAccount = bank.findAccount(checkId);

                    if(checkAccount != null){
                     checkAccount.checkBalance();
                    }else{
                        System.out.println("Account not found\n");
                    }
                    break;
                case 7:
                    System.out.print("Enter Account Number: ");
                    int historyId = sc.nextInt();
                    BankAccount historyAccount = bank.findAccount(historyId);

                    if(historyAccount != null){
                        historyAccount.showTransactionHistory();
                    }else{
                        System.out.println("Account not found\n");
                    }
                    break;
                case 8:
                    System.out.print("Enter Account Number : ");
                    int searchId = sc.nextInt();

                    BankAccount found = bank.findAccount(searchId);
                    if(found != null){
                        found.displayDetails();
                    }else{
                        System.out.println("Account not found !\n");
                    }
                    break;
                case 9:
                    System.out.println("Enter Account Number: ");
                    int deleteId = sc.nextInt();
                    bank.deleteAccount(deleteId);
                    break;
                case 10:
                    System.out.println("Enter Account number: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter new Account holder name: ");
                    String newName = sc.nextLine();
                    bank.updateAccount(updateId, newName);
                    break;

                default:
                    System.out.println("Invalid choice!\n");
            }
        }
    }
}
