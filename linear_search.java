import java.util.ArrayList;

public class linear_search {
    public static void main(String[] args) {
        int arr []={2,4,2,6,2,2,2,2,8,1,9};
        int target=2;

        //it will return the index of targeted element!!!!!!!
        // if(search(arr,0,target)!=-1){
        //     System.out.print("element found at position "+search(arr,0,target));
        // }else{
        //     System.out.println("element not found");
        // } 

        //it will store the index in the Array list and then at the end we will print the list
        // and return type will be void bcoz it is returning anything!!!
        // search_all(arr, 0, target);
        // System.out.println(List);


        //it will return the Array list and will be printed.passing it into an arguments.
        // System.out.println(search_return_list(arr, 0, target,new ArrayList<>()));


            System.out.println(searching(arr, 0, target));
    }


    // static int search(int[] arr, int i,int target) {
    //     if(i==arr.length){
    //         return -1;
    //     }
    //     if(arr[i]== target){
    //         return i+1;
    //     }
    //     return search(arr,++i,target);
    // }


    static ArrayList<Integer> List=new ArrayList<>();
    // static void search_all(int[] arr, int i,int target) {
    //     if(i==arr.length){
    //         return ;
    //     }
    //     if(arr[i]== target){
    //         List.add(i) ;
    //     }
    //     search_all(arr,++i,target);
    // }


    // static ArrayList<Integer> search_return_list(int[] arr, int i,int target,ArrayList<Integer> List) {
    //     if(i==arr.length){
    //         return List ;
    //     }
    //     if(arr[i]== target){
    //         List.add(i) ;
    //     }
    //     return search_return_list(arr,++i,target,List);
    // }



    static ArrayList<Integer> searching(int[] arr, int i,int target) {
        ArrayList<Integer> list=new ArrayList<>();
        if(i==arr.length){
            return list ;
        }
        if(arr[i]== target){
            list.add(i) ;
        }
        ArrayList<Integer> add_from_below_calls= searching(arr,++i,target);
        list.addAll(add_from_below_calls);
        return list;
    }
}
