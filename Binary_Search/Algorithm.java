package LEET_CODE_QUESTIONS.Binary_Search;

import java.util.Scanner;

public class Algorithm {
    public static int binary_Search(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                
                return mid;
            
            } else if (arr[mid] < target) {
                
                left = mid + 1;

            } else {
            
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = new int[] { 2, 12, 24, 35, 46, 56, 67, 78 };
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the target element to find id : ");
        int element = sc.nextInt();
        System.out.println(binary_Search(arr, element));
        sc.close();
    }
}
