public class XOR {
    public static void main(String[] args) {
        int a=3;
        int b=9;
        int ans = xor(b)^xor(a-1);
        System.out.println(ans);
    }
    static int xor(int b){
        if(b%4==0){
            return b;
        }
        if(b%4==1){
            return 1;
        }
        if(b%4==2){
            return b+1;
        }
            return 0;
        
    }
}
