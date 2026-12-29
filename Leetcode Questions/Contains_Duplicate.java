Q. Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
   Input: nums = [1,2,3,1]
   Output: true

import java.util.Arrays;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n = nums.length ;
        Arrays.sort(nums);
        for(int i = 0 ; i < n-1; i++){
            if(nums[i] == nums[i+1]){
                return true;
            }
        }
        return false ;
    }
}
