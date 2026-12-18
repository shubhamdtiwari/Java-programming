package DSA_topics.Recursion.subSet;

import java.util.ArrayList;

public class permutationOfString {
    public static void main(String[] args) {
        // permutation("", "nul");

        ArrayList<String> ans = permutationList("", "acb");
        System.out.println(ans);
        System.out.println(permutationCount("", "null"));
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

     static ArrayList<String> permutationList(String p, String up){
        if(up.length() == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> ans = new ArrayList<>();

        for(int i = 0; i <= p.length(); i++){
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            ans.addAll(permutationList(f + ch + s, up.substring(1)));
        }
        return ans;
    }

     static int permutationCount(String p, String up){
        if(up.length() == 0){
            return 1;
        }
        char ch = up.charAt(0);

        int count = 0;
        for(int i = 0; i <= p.length(); i++){
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            count += permutationCount(f + ch + s, up.substring(1));
        }
        return  count;
    }
}
