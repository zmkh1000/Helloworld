import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.ArrayList;

public class BankApp2 {
    public static void main(String[] args) {
        System.out.println("Velkommen til BankApp2");
        Account a1;
        a1 = new Account("Joe Pass", 1.5);
        Account a2 = new Account("Brian May", 1.5);
        Account a3 = new Account("Jimmy H", 2);
        a1.deposit(50);
        a2.deposit(100);
        a2.withdraw(500);
        a1.deposit(1000);
        // a1.balance=100000;
        // a1.owner="Bjørn";
        a1.anualInterest();
        a2.anualInterest();
       // System.out.println(a1);
        //System.out.println(a2);
        //System.out.println(a3);
        a1.printTransactions();
        a2.printTransactions();
        a3.printTransactions();
    }
} // class BankApp2

class Account {
    protected int accountNo;
    protected String owner;
    protected double balance;
    protected double interestRate; //rente i %
    protected ArrayList<Transaction> transactions=new ArrayList<>();
    static private int no0fAccount=0;

    public Account(String ow, double ir) {
        no0fAccount++;
        accountNo=no0fAccount;
        owner = ow;
        balance =0;
        interestRate = ir;
    }
    public static int  getNo0fAccount() {
        return no0fAccount;
    }

    public void deposit(double amount) {
        balance =balance+ amount;
        Transaction t=new Transaction("Indsat",amount,balance);
        transactions.add(t);
    }
    public void withdraw(double amount) {
        balance =balance-amount;
        transactions.add(new Transaction("Hævet",amount,balance));
    }
    public void anualInterest() {
        double interest = (balance * interestRate) / 100;
        balance = balance + interest;
        transactions.add(new Transaction("Renter",interest,balance));
    }

    public void printTransactions() {
        System.out.println(toString());
        System.out.println("Tekst\tDato\tBeløb\tSaldo");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println();
    }
    public String toString() {
        return"Konto: "+accountNo+"\t"+owner+"\t"+balance;
    }
} // class Account

class Transaction {
    String text;
    LocalDate date;
    double amount;
    double newBalance;

    Transaction(String text, double amount, double newBalance) {
        this.text = text;
        date=LocalDate.now();
        this.amount = amount;
        this.newBalance = newBalance;
    }
    public String toString() {
        return text+"\t"+date+"\t"+amount+"\t"+newBalance;
    }
} // class Transaction