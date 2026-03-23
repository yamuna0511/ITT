import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt())return;
        int n=sc.nextInt();
        int k=sc.nextInt();
        
        int[] f=new int[n+ 1];
        List<Integer>numbers=new ArrayList<>();
        f[0]=1;
        for(int i=1;i<=n;i++){
            f[i]=f[i-1]*i;
            numbers.add(i);
        }
        k--;
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<=n;i++){
            int idx=k/f[n-i];
            sb.append(numbers.get(idx));
            numbers.remove(idx);
            k%=f[n-i];
        }
        System.out.println(sb.toString());
        sc.close();
    }
}