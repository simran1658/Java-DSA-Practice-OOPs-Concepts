public class sum {
    public static void main(String[] args) {
        System.out.println(sums(5));
    }

    static int sums(int n){
        if(n==0)
            return 0;
        else{
            return n+sums(n-1);
        }
    }
}
