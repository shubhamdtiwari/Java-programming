package DSA_topics.Recursion.subSet;

public class stream {
    public static void main(String[] args) {
        skip("", "baccsfaa");
    }
    static void skip(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        if(ch == 'a'){
            skip(p, up.substring(1));
        }else{
            skip(p + ch, up.substring(1));
        }
    }

    static String skip(String up){
        if(up.isEmpty()){
            return "";
        }

        char ch = up.charAt(0);

        if(ch == 'a'){
           return skip(up.substring(1));
        }else{
            return ch + skip(up.substring(1));
        }
    }
}
