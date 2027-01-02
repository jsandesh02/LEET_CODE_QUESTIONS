package LEET_CODE_QUESTIONS.Sorting;

import java.util.Arrays;

public class Selection_sort {
    public static void selection(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {

            int midIndex = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] <= arr[midIndex]) {
                    midIndex = j;
                }

            }
            int temp = arr[i];
            arr[i] = arr[midIndex];
            arr[midIndex] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int arr[] = new int[] { 9, 8, 5, 4, 6, 2, 1, 7 };
        selection(arr);
    }
}
