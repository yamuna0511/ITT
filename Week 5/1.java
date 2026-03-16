// You are using Java
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i,sum=0;
        int s=10;
        for(i=0;i<n;i++)
        {
            
            sum+=s;
            s*=2;
        }
        System.out.println(sum);
    }
}