class BankAccount {
    int accNumber;
    String accountHolder;
    double balance;

    BankAccount(int accno,String name,double b) {
        accNumber=accno;
        accountHolder =name;
        balance =b;
    }

    void displayAccountInfo() {
        System.out.println("Account Number: " + accNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class AccountTest{
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1025,"Ankush",2300);
        acc.displayAccountInfo();
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}