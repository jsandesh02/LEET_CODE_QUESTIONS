package LEET_CODE_QUESTIONS.Binary_Search;

import java.util.Scanner;

public class Algo_using_recursion {

    public static int binary_Search(int[] arr, int start, int end, int target) {
            if(start > end){
                return -1;
            }


        int mid = (start + end) / 2;

        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            return binary_Search(arr, mid + 1, end, target);

        } else {

            return binary_Search(arr, start, mid - 1, target);
        }

    }

    public static void main(String[] args) {

        int arr[] = new int[] { 2, 12, 24, 35, 46, 56, 67, 78 };
        int start = 0;
        int end = arr.length - 1;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the target element to find id : ");
        int element = sc.nextInt();

        int index = binary_Search(arr, start, end, element);
        if (index == -1) {
            System.out.println("Element  not found ");
        } else {
            System.out.println("Element found at index : "+ index);
        }
        sc.close();
    }
}
