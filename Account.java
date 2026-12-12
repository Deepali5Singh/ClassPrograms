import java.util.Scanner;
public class Account{
   void displayDetail(String name, String bankName, int balance) { // function display the details of accountholder
   System.out.println("Account holder name is : " + name);
   System.out.println("Bank name is"  + bankName);
   System.out.println("The available balance is " + balance);
   }

public static void main (String[] args) { // main method
     Account cust = new Account ();
     Scanner scan = new Scanner(System.in);
     String name = scan.nextLine();
     String bankName = scan.nextLine();
     int balance = scan.nextInt();

     cust.displayDetail(name, bankName, balance);
}

}