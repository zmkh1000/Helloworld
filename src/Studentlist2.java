import java.io.*;
import java.util.ArrayList;

public class Studentlist2 {
    public static void main(String[] args) throws IOException {
        FileReader fil = new FileReader("src//Studentlist.txt");
        BufferedReader ind = new BufferedReader(fil);
        ArrayList<Student> list=new ArrayList<>();

        String linje = ind.readLine();
        while (linje != null)
        {
            String[] bidder = linje.split(";");
            Student s=new Student();
            s.eMail=bidder[0];
            s.firstName=bidder[1];
            s.lastName=bidder[2];
            s.hold=bidder[3];
            list.add(s);
            linje = ind.readLine();
        }
        ind.close();
        list.sort(null);
        System.out.println(list);
        for (Student s:list) {
            System.out.println(s);
        }
        save(list);
        } //main()

    static void save(ArrayList<Student> l) throws IOException {
        FileWriter fil = new FileWriter("src//Studentlist2Sorted.txt");
        PrintWriter ud = new PrintWriter(fil);
        for (Student s:l) {
            ud.println(s);
        }
        ud.close();
    }
    }
class Student implements Comparable<Student>{
    String firstName;
    String lastName;
    String eMail;
    String hold;

    public String toString(){
        return firstName+" "+lastName+" "+eMail;
    }

    public int compareTo(Student s){
        //return lastName.compareTo(s.lastName);
        return firstName.length()-s.firstName.length();
    }
}