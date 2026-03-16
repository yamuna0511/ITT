// You are using Java
import java.util.*;
import java.util.Scanner;

public class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        int i;
        for(i=0;i<a.length();i++)
        {
            if(a.charAt(i) == ' ')
            {
                continue;
            }
            else{
                System.out.print(a.charAt(i));
            }
        }
    }
}