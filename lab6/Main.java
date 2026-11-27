import transaction.Account;
import reports.TransactionReport;

class Main {
    public static void main(String[] args) {

        Account acc = new Account(101, 5000);

        System.out.println("Initial Balance: Rs. " + acc.getBalance());

        acc.deposit(2000);

        acc.withdraw(1500);

        acc.withdraw(10000);

        TransactionReport report = new TransactionReport();

        report.generateReport(acc);
        System.out.println("Ankush Shenoy - 1WA25CS037");
    }
}