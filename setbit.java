public class setbit {
    public static void main(String[] args) {
        // int n=2;
        // int count=0;
        // while(n>0){
        //     if((n&1)==1){
        //         count=count+1;
        //     }
        //     n=n>>1;
        // }
        // System.out.println(count);

        int n=9;
        System.out.println(Integer.toBinaryString(n));
        System.out.println(setbits(n));

        
    }
    private static int setbits(int n){
            int count=0;
            while(n>0){
                count++;  
                // n=n-(n& -n);
                n=n&(n-1);
            }
            return count;
        }
}
