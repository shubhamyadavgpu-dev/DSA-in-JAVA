Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.
Example :  Input: nums = [3,0,1]
            Output: 2


class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length ;
        int arr_sum = 0;
        int sum = 0;
        sum = n*(n+1)/2;
        for(int i = 0 ; i < nums.length ; i++){
           arr_sum+=nums[i];
        }
        return sum-arr_sum;
    }
}
