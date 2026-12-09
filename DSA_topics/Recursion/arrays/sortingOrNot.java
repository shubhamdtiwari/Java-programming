package DSA_topics.Recursion.arrays;

public class sortingOrNot {
    public static void main(String[] args) {
        int[] arr = {1,3,5,5,6,8};

        System.out.println(cheak(arr, 0));
    }

    static boolean cheak(int[] arr, int i){
        if(i == arr.length - 1){
            return true;
        }
        return arr[i] <= arr[i + 1] && cheak(arr, i + 1);
    }
}
