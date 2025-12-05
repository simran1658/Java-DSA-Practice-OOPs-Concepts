import java.util.Arrays;
public class dp {

    //memoization method 
    // time complexity: O(N)
    // space complexity: O(N)+O(N)
    // private static int fibo(int[] arr,int n){
    //     if(n<=1){
    //         return n;
    //     }
    //     if(arr[n]!=-1){
    //         return arr[n];
    //     }
    //     return arr[n]=fibo(arr,n-1)+fibo(arr, n-2);
    // }

    public static void main(String[] args) {

        // tabulation method 
        // time complexity: O(N)
        // space complexity: O(N)
        // if(n==0 || n==1){
        //     return 1;
        // }
        // int n=3;
        // int arr[] =new int[n+1];
        // Arrays.fill(arr,-1);
        // arr[0]=1;
        // arr[1]=1;
        // for(int i=2;i<=n;i++){
        //     arr[i]=arr[i-1]+arr[i-2];
        // }
        // System.out.println(arr[n]);

        //optimisation code............space gets optimise as it is using an array
        // int n=5;
        // int prev2=0; 
        // int prev1=1;
        // for(int i=2;i<=n;i++){
        //     int curr=prev2 + prev1;
        //     prev2=prev1;
        //     prev1=curr;
        // }
        // System.out.println(prev1);
    }
}
