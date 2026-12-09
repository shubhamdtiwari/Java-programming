package DSA_topics.Recursion.arrays;

import java.util.ArrayList;

public class gettingAlltargetEl {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5,5,6,8};
        findAllIndex(arr, 5, 0);
        System.out.println(list);
    }

    static ArrayList<Integer> list = new ArrayList<>();

    static void findAllIndex(int[] arr, int target, int i){
        if(i == arr.length){
            return;
        }

        if(arr[i] == target){
            list.add(i);
        }

        findAllIndex(arr, target, i + 1);
    }
}
