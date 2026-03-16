// You are using Java
import java.util.*;

public class Main{
    public static void main(String[] args)
    {
        int s=0;
        int rem=0;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        while(n>0){
            rem=n%10;
            s=s*10+rem;
            n/=10;
        }
        System.out.println(s);
    }
}