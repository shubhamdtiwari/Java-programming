package DSA_topics.Recursion;

import java.util.ArrayList;

public class diceWithMoreFace {
    public static void main(String[] args) {
        diceFace("", 6, 8);
    }

    static void diceFace(String p, int target, int face){
        if(target == 0){
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= face && i <= target; i++) {
            diceFace(p + i, target - i, face);
        }
    }

    static ArrayList<String> diceFaceList(String p, int target, int face){
        if(target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list = new ArrayList<>();


        for (int i = 1; i <= face && i <= target; i++) {
            list.addAll(diceFaceList(p + i, target - i, face));
        }

        return list;
    }
}
