public class print_subsequence {

    // static void  subsequence_char(String st,String original){
    //     if(original.isEmpty()){
    //         System.out.println(st);
    //     }
    //     else{
    //         char ch= original.charAt(0);
    //         if(ch=='a'){
    //             subsequence(st, original.substring(1));
    //         }
    //         else{
    //             subsequence(st+ch, original.substring(1));
    //         }
    //     }
    // }

    static String subsequence_string(String original_string){
        if(original_string.isEmpty()){
            return " ";
        }
        if(original_string.startsWith("hell")){
            return subsequence_string(original_string.substring(4));
        }
        else{
            return original_string.charAt(0) +subsequence_string(original_string.substring(1));
        }
    }

    static String subsequence(String st){
        if(st.isEmpty()){
            return " ";
        } 
        if(st.startsWith("app") && !st.startsWith("apple")){
            return subsequence(st.substring(3));
        }
        else{
            return st.charAt(0)+subsequence(st.substring(1));
        }
       }
    public static void main(String[] args) {
        // subsequence("", "aabraa kaa daabra gilli gilli chuuu");
        // System.out.println(subsequence_string("go to hell heaven man you have made my life like a hell heaven !!"));
        // System.out.println(subsequence("u wanna eat apple while using the instagram app."));
    }
}
