import java.util.Arrays;

public class missing_no {
    public static void main(String[] args) {
        int arr[] = { 3, 5, 2, 1, 4 };
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }


    static int sort(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] ;
            if (arr[i]<arr.length && arr[i] != arr[correct]) {
                int temp = arr[i];
                arr[i] = arr[correct];
                arr[correct] = temp;
            } else {
                i++;
            }

        }
        for (int j=0;j<arr.length;j++){
            if(arr[i]!=i){
                return i;
            }
        }
        return arr.length;
}
}
