// Given an integer array nums, return true if it is sorted in non-decreasing order. Otherwise, return false.

// Example 1
// Input: nums = [1, 2, 2, 4, 5]

// Output: true

// Explanation: Every element is greater than or equal to the previous element, so the array is sorted.

// Example 2
// Input: nums = [1, 3, 2, 4]

// Output: false

// Explanation: nums[2] = 2 is smaller than nums[1] = 3, so the sorted order breaks.

public class CheckSorted{
    public boolean isSort(int []arr){

        for(int i =1; i<arr.length;i++){
            if(arr[i]<arr[i]-1){
                return false;
            }
        }

        return true;
    }

    public static void main(String[]args){
        int[] arr = {1,2,5,4,5};
        CheckSorted sc = new CheckSorted();
        
        System.out.println(sc.isSort(arr));
    }
}