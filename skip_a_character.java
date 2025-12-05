public class skip_a_character {
    public static void main(String[] args) {
        // character("", "baccad");
        // System.out.println(character1("baccaappled"));
        // skip_string("","bacccapplesimranmj");
        System.out.println(skipAppNotApple("simranapplubsimran"));
    }

    static void character(String str1,String up){
        if(up.isEmpty()){
            System.out.println(str1);
            return;
        }

        char ch= up.charAt(0);
        if (ch== 'a'){
            character(str1,up.substring(5));
        }
        else{
            character(str1+ch,up.substring(1));
        }
    }

    static String character1(String up){
        if(up.isEmpty()){
            return "";
        }

        char ch= up.charAt(0);
        if (ch== 'a'){
            return character1(up.substring(1));
        }
        else{
            return ch+character1(up.substring(1));
        }
    }

    static void skip_string(String str1,String up){
        if(up.isEmpty()){
            System.out.println(str1);
            return;
        }

        char ch= up.charAt(0);
        if (up.startsWith("apple")){
            skip_string(str1,up.substring(5));
        }
        else{
            skip_string(str1+ch,up.substring(1));
        }
    }


    static String skipAppNotApple(String up){
        if(up.isEmpty()){
            return "";
        }

        char ch= up.charAt(0);
        if (up.startsWith("app") && !up.startsWith("apple")){
            return skipAppNotApple(up.substring(3));
        }
        else{
            return ch+skipAppNotApple(up.substring(1));
        }
    }
}
