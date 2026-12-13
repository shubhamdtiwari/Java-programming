package DSA_topics.Recursion.subSet;

import java.util.ArrayList;

public class withAcii {
    public static void main(String[] args) {
        sub("", "abc");
        System.out.println(subsets("", "abc"));
    }

    static void sub(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        sub(p + ch, up.substring(1));
        sub(p, up.substring(1));
        sub(p + (ch + 0), up.substring(1));
    }

    static ArrayList<String> subsets(String p, String up){;
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        ArrayList<String> first = subsets(p + ch, up.substring(1));
        ArrayList<String> second = subsets(p, up.substring(1));
        ArrayList<String> third = subsets(p + (ch + 0), up.substring(1));

        first.addAll(second);
        first.addAll(third);

        return first;
        
    }
}
