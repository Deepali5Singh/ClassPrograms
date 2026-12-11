import java.util.Scanner;
public class StudentMangementSystem{
    void display (String name, int Class, char Section, int RollNo){
System.out.println("Name of the student is : " + name);
System.out.println("Class of the student is : " +Class);
System.out.println("Section of the student is : " +Section);
System.out.println("Roll number of student is :  " +RollNo);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        int Class = scan.nextInt();
        char Section = scan.next().charAt(0);
        int RollNo = scan.nextInt();
StudentMangementSystem Student = new StudentMangementSystem();
      Student.display(name, Class, Section, RollNo);
        
    }
}