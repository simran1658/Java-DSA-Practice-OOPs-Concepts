public class print {
    public static void main(String[] args) {
        natural_number(5);
    }

    static void natural_number(int n){
        if(n==1){
            System.out.println(1);
            return;
        }          
        
        natural_number(n-1);
        System.out.println(n);

        
    }
}
