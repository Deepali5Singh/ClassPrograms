import  java.util.Scanner;
public class FindElement{
    public static void  main(String[] arg){
        int arr [] ={2,4,4,6,0, 8,5};
Scanner scan = new Scanner(System.in);
int target = scan.nextInt();
int flag =0;
for(int i = 0; i<arr.length-1; i++){
    if(arr[i]== target){
        System.out.println("The target found at the index "+i);
        flag = 1;
        break;
    }
}
if(flag==0){
    System.out.println("Target not found");
}
    }
}