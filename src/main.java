import java.math.BigDecimal;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Accountholder");
        String accountHolder=sc.nextLine();
        System.out.println("enter balance");
        BigDecimal balance=sc.nextBigDecimal();
        sc.nextLine();
        System.out.println("Enter Name");
        String name=sc.nextLine();
        System.out.println("Enter Age");
        int age =sc.nextInt();
        while (age<0){
            System.out.println("Enter valid age");
            age=sc.nextInt();
        }
        costumer first=new costumer(name,age);

        first.display();
        BankAccount one=new BankAccount(accountHolder,balance);
        one.displayAccount();

    }
}
