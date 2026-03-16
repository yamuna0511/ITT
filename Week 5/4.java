import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        int i,k,j;
        boolean found=false;
        for(i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        k=sc.nextInt();
        for(i=0;i<n;i++)
        {
           for(int l=i+1;l<n;l++)
           {
               j=a[i]+a[l];
               if(j==k){
                   found=true;
                   break;
               }
               
           }
        }
        if(found)
        {
            System.out.println("Array has two elements with given sum"+k);
        }
        else{
            System.out.println("Array doesn't have two elements with given sum"+k);
        }
        
    }
        
}