public class sqrt {
    public static void main(String[] args) {
        int n=362;
        int p=2;

        System.out.println(sqrts(n,p));
    }
    static double sqrts(int n ,int p){
        int low=0;
        int high=n;
        double root=0.0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(mid*mid==n){
                return mid;
            }
            else if(mid*mid<n){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        double x =0.1;
    for(int i=0;i<p;i++){
        while(root*root<=n){
            root+=x;
        }
        root-=x;
        x/=10;
    }
    return root;
    }
}
