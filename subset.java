import java.util.ArrayList;

public class subset {
    public static void main(String[] args) {
        // subsets("", "sim");
        System.out.println(subsets("", "don"));
    }

    // static void subsets(String st,String original_st){
    //     if(original_st.isEmpty()){
    //         System.out.println(st);
    //         return;
    //     }

    //     char ch=original_st.charAt(0);
    //     subsets(st,original_st.substring(1));
    //     subsets(ch+st, original_st.substring(1));
        
    // }

    static ArrayList<String> subsets(String st,String original_st){
        if(original_st.isEmpty()){
            ArrayList<String> list= new ArrayList<>();
            list.add(st);
            return list;
        }

        char ch=original_st.charAt(0);
        ArrayList<String> left = subsets(st, original_st.substring(1));
        ArrayList<String> right= subsets(st+ch ,original_st.substring(1));
        right.addAll(left);
        return right;
    }
}
