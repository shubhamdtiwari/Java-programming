package DSA_topics.Recursion.subSet;

public class permutationOfString {
    public static void main(String[] args) {
        permutation("", "nul");
    }

    static void permutation(String p, String up){
        if(up.length() == 0){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);

        for(int i = 0; i <= p.length(); i++){
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            permutation(f + ch + s, up.substring(1));
        }
    }
}
