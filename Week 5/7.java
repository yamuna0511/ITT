// You are using Java
import java.util.*;
import java.util.Scanner;

public class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        int left=0;
        int c=0;;
        int right=a.length()-1;
        
        while(left<right){
            if(a.charAt(left)!= a.charAt(right))
            {
                c=0;
                break;
            }
            else{
                left++;
                right--;
                c++;
            }
            
        }
        if(c>0){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}