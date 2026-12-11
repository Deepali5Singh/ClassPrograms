import java.util.Scanner;
public class NextLine{
    public static void main(String[] args){
 Scanner scan = new Scanner(System.in);
 
 System.out.println("Enter your name");
 String name = scan.nextLine();
 System.out.println("Your name is :" + name);

 System.out.println("Enter your age");
 int age =  scan.nextInt();
 System.err.println("Your age is : " + age);

 System.out.println("Enter your height");
 float height =  scan.nextFloat();
 System.err.println("Your height is : " + height);
    }
}