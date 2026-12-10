package DSA_topics.Recursion;

import java.util.Arrays;

public class selectionSort {
    public static void main(String[] args) {
        int[] arr = {4,3,2,1,9,7,0,8};
        sort(arr, arr.length,0,0);
        System.out.println(Arrays.toString(arr));
    }

    static void sort(int[] arr, int r, int c, int max){
        if(r == 0){
            return;
        }

        if(c < r){
            if(arr[c] > arr[max]){
                sort(arr, r, c + 1, c);
            }else{
                sort(arr, r, c + 1, max);
            }
        }else {
            int temp = arr[max];
            arr[max] = arr[r -1];
            arr[r - 1] = temp;

            sort(arr, r - 1, 0, 0);
        }
    }

    static void sort(int[] arr, int r){
        if(r <=1){
            return;
        }

        swap(arr, getMaxIndex(arr, 0, r - 1), r - 1);
        sort(arr, r - 1);
        
    }

    static int getMaxIndex(int[] arr, int s, int e) {
        int max = s;

        for (int i = s; i <= e; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

    static void swap(int[] arr,int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
