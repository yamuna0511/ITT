// You are using Java
import java.util.Scanner;

public class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        do{
            count++;
            n/=10;
        }while(n>0);
        System.out.println(count);
        
    }
}