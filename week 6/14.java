import java.util.Scanner;
class subsequence
{
    static int maxAlternateSum(int arr[], int n)
    {
     if(n==0)return 0;
            return arr[0]+findMax(arr,n,1,arr[0],true);
        }
static int findMax(int[] arr,int n,int index,int pv,boolean es){
    if(index>=n)return 0;
    int max_sum=findMax(arr,n,index+1,pv,es);
    if(es){
        if(arr[index]<pv){
            max_sum=Math.max(max_sum,arr[index]+findMax(arr,n,index+1,arr[index],true));
        }
    }
    return max_sum;
}
