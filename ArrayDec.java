import java.util.Scanner;

public class ArrayDec {
public static void main(String[] args){
    int[] arr1 = new int [5]; // declaration of array
    int arr [] = {2, 4, 6, 8};
    for (int i = 0; i<arr.length-1; i++){
        System.out.println(arr[i]);
    }
    // another way
    System.out.println("another way");
    System.out.println(arr[0]);
    System.out.println(arr[1]);
    System.out.println(arr[2]);

    Scanner scan = new Scanner(System.in);

    arr1[1] = scan.nextInt();// by this we can take individual index input;
    System.out.println(arr1[0]);
    System.out.println(arr1[1]);
    System.out.println(arr1[2]);
      System.out.println(arr1[3]);
    System.out.println(arr1[4]);
}
}