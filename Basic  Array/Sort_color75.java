
// You are given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

// We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

// You must solve this problem without using the library's sort function.

 

// Example 1:

// Input: nums = [2,0,2,1,1,0]

// Output: [0,0,1,1,2,2]

// Explanation:

// The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.

// Example 2:

// Input: nums = [2,0,1]

// Output: [0,1,2]

// Explanation:

// The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.

import java.util.Arrays;

public class Sort_color75 {
    public static  void sortColors(int[] nums) {
         
        //  int zero = 0;
        // int one = 0;
        // int two = 0;

        // // Step 1: Count 0, 1 and 2
        // for (int i = 0; i < nums.length; i++) {
        //     if (nums[i] == 0) {
        //         zero++;
        //     } else if (nums[i] == 1) {
        //         one++;
        //     } else {
        //         two++;
        //     }
        // }

        // // Step 2: Insert 0s
        // int index = 0;

        // for (int i = 0; i < zero; i++) {
        //     nums[index] = 0;
        //     index++;
        // }

        // // Step 3: Insert 1s
        // for (int i = 0; i < one; i++) {
        //     nums[index] = 1;
        //     index++;
        // }

        // // Step 4: Insert 2s
        // for (int i = 0; i < two; i++) {
        //     nums[index] = 2;
        //     index++;
        // }
        // System.out.println(Arrays.toString(nums));


        int low =0;
        int mid =0 ;
        int high= nums.length-1;

        while(mid<=high){

            if(nums[mid]==0){
                int temp = nums[low];
                nums[low]=nums[mid];
                nums[mid]=nums[temp];

                low++;
                mid++;
            }
            else if( nums[mid]==1){
                mid++;
            }else{
                int temp = nums[high];
                nums[high]=nums[mid];
                nums[mid]=temp;

                mid++;
                high--;

            }
            

        }System.out.println(Arrays.toString(nums));
    }

    
    public static void main(String[] args) {
        int arr [] ={2,0,2,1,1,0};
        // Arrays.sort(arr);
        sortColors(arr);
        
    }   
}
