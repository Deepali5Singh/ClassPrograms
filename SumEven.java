import java.util.Scanner;

public class SumEven{
    public static void main(String[] args)
    {
Scanner Scan = new Scanner(System.in);
int start = Scan.nextInt();
int end = Scan.nextInt();
int EvenSum = 0;
int OddCount = 0;
for(int i = start; i <= end ; i++){
    if(i % 2 == 0) {
        EvenSum = EvenSum + i ;
    }
    else{
        OddCount ++;
    }
}
System.out.println("Even Sum: " + EvenSum);
System.out.println("Odd count: " +OddCount);
    }
}