package DSA_topics.Recursion.arrays;

import java.util.ArrayList;

public class gettingAlltargetEl {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5,5,6,8};
        // ArrayList<Integer> list = new ArrayList<>();
        // findAllIndex(arr, 5, 0);
        // System.out.println(list);
        // System.out.println(findAllIndex(arr, 5, 0, list));
        System.out.println(findIndex(arr, 5, 0));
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

    static ArrayList<Integer> findAllIndex(int[] arr, int target, int i, ArrayList<Integer> list){
        if(i == arr.length){
            return list;
        }

        if(arr[i] == target){
            list.add(i);
        }

        return findAllIndex(arr, target, i + 1, list);
    }

    static ArrayList<Integer> findIndex(int[] arr, int target, int i){
        if(i == arr.length){
            return new ArrayList<>();
        }
        ArrayList<Integer> list = findIndex(arr, target, i + 1);
        if(arr[i] == target){
            list.addFirst(i);
        }
        return list;
    }
}
