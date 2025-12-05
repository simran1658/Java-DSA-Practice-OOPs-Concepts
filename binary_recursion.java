public class binary_recursion {
    public static void main(String[] args) {
        int arr[]={5,6,7,8,9,1,2,3};
        int target=2;
        System.out.println(binary(arr, target, 0, arr.length-1));
    }

    static int binary(int []arr,int target,int s,int e){
        if(s>e){
            return -1;
        }
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(arr[s]<=arr[mid]){
                if(target<=arr[mid] && target>=arr[s]){
                    return binary(arr, target, s, mid-1);
                }
                else{
                    return binary(arr, target, mid+1, e);
                }
            }
            if(target>=arr[mid] && target<=arr[e]){
                   return binary(arr, target, mid+1, e);
            }
            else{
                return binary(arr, target, s, mid-1);
            }
        }
    }

