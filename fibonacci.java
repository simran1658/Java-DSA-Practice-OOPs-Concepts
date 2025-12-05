public class fibonacci{
    static int fibonaci(int n){
        if (n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        else{
            return fibonaci(n-1)+fibonaci(n-2);
        }

    }
    public static void main(String[] args) {
        int n =6;
        System.out.println(fibonaci(n));
    }
}