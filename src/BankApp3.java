import java.time.LocalDate;
import java.util.ArrayList;

public class BankApp3 {
    public static void main(String[] args) {
        Account a1=new Indlaan("Jill", 2.5);
        a1.deposit(100);
        a1.withdraw(50);
        a1.withdraw(100);


        Account a2=new Hojrente("Per", 8, 1000, LocalDate.of(2026,1,1));
        a2.deposit(100);
        a2.withdraw(500);

        ArrayList<Account> list=new ArrayList<>();
        list.add(a1);
        list.add(a2);
        for(Account a:list){
            a.deposit(100);
            a.anualInterest();
            a.printTransactions();
        }

    }
}
class Indlaan extends Account {
    Indlaan(String ow, double ir) {
        super(ow,ir);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Der er ikke penge nok på kontoen. Saldo=" + balance);
        }else{
            super.withdraw(amount);
        }
    }
} // class Indlaan

class Hojrente extends Account {
    LocalDate releaseDate;

    Hojrente(String ow, double ir, double amount, LocalDate date) {
        super(ow,ir);
        releaseDate = date;
        super.deposit(amount);
    }
    public void deposit(double amount) {
        System.out.println("Du kan ikke sætte penge ind på denne konto");
    }
    public void withdraw(double amount) {
        LocalDate today=LocalDate.now();
        if (today.isBefore(releaseDate)) {
            System.out.println("Saldoen er bundet frem til" + releaseDate);
        }else{
            super.withdraw(amount);
        }
    }
}