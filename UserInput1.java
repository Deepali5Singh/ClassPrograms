import java.util.Scanner;
public class UserInput1{
    public  static void main(String[] args){
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter the value of byte");
    int a = scan.nextByte();
      System.out.println("Byte value is : "+ a);
       System.out.println("Enter the value of short");
    short b = scan.nextShort();
      System.out.println("Byte value is : "+ b);

       System.out.println("Enter the value of int");
   int c = scan.nextInt();
      System.out.println("Byte value is : "+ c);

       System.out.println("Enter the value of long");
    long d  = scan.nextLong();
      System.out.println("Byte value is : "+ d);
       System.out.println("Enter the value of float");
    float e = scan.nextFloat();
      System.out.println("Float value is : "+ e);

        System.out.println("Enter the value of double");
    double f = scan.nextDouble();
      System.out.println("Double value is : "+ f);

        System.out.println("Enter the value of boolean");
    boolean g = scan.nextBoolean();
      System.out.println("Float value is : "+ g);
}
}