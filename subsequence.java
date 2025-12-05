import java.util.ArrayList;

public class subsequence {
    public static void main(String[] args) {
        // subs("", "123");
        System.out.println(subseq("", "abc"));
    }

    static void subs(String ch,String up){
        if(up.isEmpty()){
            System.out.print(" "+ch);
            return;
        }

        else{
            char p=up.charAt(0);
            subs(ch,up.substring(1));
            subs(p+ch,up.substring(1));
        }
    }

    static ArrayList<String> subseq(String str,String up){
        if(up.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            list.add(str);
            return list;
        }

        else{
            char ch=up.charAt(0);
            ArrayList<String>left=subseq(ch+str,up.substring(1));
            ArrayList<String>right=subseq(str, up.substring(1));
            left.addAll(right);
            return left;
        }
    }
}
