import java.util.Scanner;

public class Main{
    public static String rwink(String s){
        int n=s.length();
        char[] result=new char[n];
        int h1Len=(n+ 1)/2;
        int h2Len=n/2;
        
        char[] h1=new char[h1Len];
        char[] h2Rev=new char[h2Len];
        
        for(int i=0;i<h1Len;i++)
        {
            h1[i]=s.charAt(2*i);

        }
        for(int i=0;i<h2Len;i++){
            h2Rev[h2Len- 1 - i]=s.charAt(2 * i + 1);
        }
        StringBuilder sb=new StringBuilder();
        for(char c:h1)sb.append(c);
        for(char c:h2Rev)sb.append(c);
        
        return sb.toString();
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextLong()){
            sc.close();
            return;
        }
        
        long nWinks=sc.nextLong();
        String currentWord=sc.next();
        String target=currentWord;
        
        int cycle=0;
        String temp=currentWord;
        do{
            temp=rwink(temp);
            cycle++;
        }while(!temp.equals(target));
        
        long effectiveReversals=nWinks%cycle;
        for(long i=0;i<effectiveReversals;i++){
            currentWord=rwink(currentWord);
        }
        System.out.println(currentWord);
        sc.close();
    }
}