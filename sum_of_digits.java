public class sum_of_digits {
    public static void main(String[] args) {
        System.out.println(summ(640));
    }

    static int summ(int n){
        if(n==0)
            return 0;
        else{
            return (n%10) +summ((n/10));
        }
    }
}
