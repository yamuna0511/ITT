import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int i;
        if(!sc.hasNext())return;
        String order=sc.next();
        if(!sc.hasNext())return;
        String s=sc.next();
        
        int[] co=new int[26];
        for(char c:s.toCharArray()){
            co[c-'a']++;
        }
        StringBuilder result=new StringBuilder();
        for(char c:order.toCharArray()){
            while(co[c-'a']>0){
                result.append(c);
                co[c-'a']--;
            }
        }
         for(i=0;i<26;i++){
            while(co[i]>0){
                result.append((char)(i+'a'));
                co[i]--;
            }
        }
        System.out.print(result.toString());
        sc.close();
    }
}