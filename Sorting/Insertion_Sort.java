package LEET_CODE_QUESTIONS.Sorting;

import java.util.Arrays;

public class Insertion_Sort {
    public static void insertion_sort(int[] arr) {

        for (int i = 1; i < arr.length ; i++) {
            int key = arr[i];
            int j = i-1;

            // for(int j = i - 1;j>=0;j--){
            //     if( arr[j]>key){
            //         arr[j+1]=arr[j];
            //     }
            // }
            // arr[j+1]= key;

            while ( j >= 0 && arr[j] > key) {
                
                arr[j+1] = arr[j];
                j--;
            }
            arr[j + 1]=key; 

        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int arr[] = new int[] { 9, 8, 5, 4, 6, 2, 1, 7 };
        insertion_sort(arr);
    }
}
