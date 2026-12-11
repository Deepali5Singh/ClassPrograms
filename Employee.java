import java.util.Scanner;

public class Employee {
  static  int montlySalary;
    void EmployeeDetails () {
     Scanner sc = new Scanner(System.in);
     int EmployeeID = sc.nextInt();
     System.out.println("The employee id is : " + EmployeeID);
     String EmployeeName = sc.nextLine();
     System.out.println("The employee name is  " + EmployeeName);
     int montlySalary;

     this.montlySalary = montlySalary =  sc.nextInt();
     System.out.println("The montly salary of employee is" + montlySalary);
    }

    void montlySalary () {
        Scanner sc = new Scanner(System.in);
       int taxes = sc.nextInt();
       int PF = sc.nextInt();
       int InHandSalary = montlySalary - (taxes + PF);
       System.out.println("The salary in hand " +  InHandSalary);
    }
    public static void main (String[] args) {
      Employee joinee = new Employee();
      joinee.EmployeeDetails();
      joinee.montlySalary();
    }
}