package LEET_CODE_QUESTIONS.Sorting;

import java.util.Arrays;

public class Bubble_Sort {
    public static void bubble_sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int count =0;

            boolean swap = false;               //array sorted asel trr iteration honar nahi prt mhnun he logic ahe 



            for (int j = 0; j < arr.length-1-i ; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];  
                    arr[j + 1] = temp;
                    
                    swap=true;              //    =====
                }

            }System.out.println(++count);
            if(!swap){
                break;                  //=====
            }
            
        }
        
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int arr[] = new int[] { 9, 8, 5, 4, 6, 2, 1, 7 };
        int arr2[] = new int[]{1,2,3,4,5,6};
        bubble_sort(arr2);
    }
}
