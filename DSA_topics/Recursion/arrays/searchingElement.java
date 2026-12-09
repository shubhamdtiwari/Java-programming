package DSA_topics.Recursion.arrays;

public class searchingElement {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5,6,7};
        System.out.println(search2(arr, 5, 0));
    }

    static int search(int[] arr, int target, int i){
        if(i == arr.length){
            return -1;
        }

        if(arr[i] == target){
            return i;
        }
        return search(arr, target, i + 1);
    }

    static boolean search2(int[] arr, int target, int i){
        if(i == arr.length){
            return false;
        }

        return (arr[i] == target) || search2(arr, target, i + 1);
    }
    

}
