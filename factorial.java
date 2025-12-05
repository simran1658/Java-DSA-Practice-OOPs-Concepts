public class factorial {
    public static void main(String[] args) {
        System.out.println(factorial_num(5));
    }

    static int factorial_num(int n){
        if(n<=0)
            return 1;
        else{
            return n*factorial_num(n-1);
        }
    }
}
