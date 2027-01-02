package LEET_CODE_QUESTIONS.Sorting;

import java.util.Arrays;

public class Selection_sort {
    public static void selection(int [] arr){
        for(int i=0; i<arr.length-1; i++){

            int mid =i;

            for(int j= i+1; j<arr.length;j++){

                if(arr[j]<=arr[mid]){
                    mid=j;
                }

            }
            int temp = arr[i];
            arr[i]= arr[mid];
            arr[mid]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int arr[] = new int[]{9,8,5,4,6,2,1,7};
        selection(arr);
    }
}
