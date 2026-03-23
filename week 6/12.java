import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        if(!sc.hasNextInt())return;
        int n=sc.nextInt();
        int[] p=new int[n];
        
        for(int i=0;i<n;i++){
            p[i]=sc.nextInt();
        }
        int mH=0;
        for(int i=0;i<n;i++){
            int cDepth=0;
            int cp=p[i];
            while(cp!=- 1){
                cDepth++;
                cp=p[cp];
            }
            if(cDepth>mH){
                mH=cDepth;
            }
        }
        System.out.println(mH);
        sc.close();
    }
}