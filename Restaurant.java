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
    public static void main(String[] args){
        Restaurant obj = new Restaurant();
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        int price1 = scan.nextInt();
        int price2 = scan.nextInt();
        int price3 = scan.nextInt();
        obj.displayCustomer(name);
         obj.displayCustomer(price1,price2);
          obj.displayCustomer(price1,price2,price3);
    }
}