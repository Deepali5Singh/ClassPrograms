import java.util.Scanner;
public class Restaurant{
    void displayCustomer(String CustomerName){
        System.out.println("Customer Name is " + CustomerName);
    }
   
     void displayCustomer(int price1,int price2){
        int total = price1 + price2;
        System.out.println("Total of two Items : " +total);
    }
      void displayCustomer(int price1,int price2,int price3){
        int total = price1 + price2 + price3;
        System.out.println("total price of three items is " + total);
    }
    public static void main(String[] args){ // by using scanner class we are taking user input
        Restaurant obj = new Restaurant(); // creating object
        Scanner scan = new Scanner(System.in); // creating scanner object for user input
        String name = scan.nextLine(); // user input full name with the spaces
        int price1 = scan.nextInt(); // user input as a integer
        int price2 = scan.nextInt();
        int price3 = scan.nextInt();
        obj.displayCustomer(name);
         obj.displayCustomer(price1,price2);
          obj.displayCustomer(price1,price2,price3);
    }
}