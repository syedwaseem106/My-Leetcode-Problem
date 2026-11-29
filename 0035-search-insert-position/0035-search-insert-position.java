class Solution {
    public int searchInsert(int[] nums, int target) {
        if(nums.length==0) return -1; // checking if the nums is equal befor starting binary search
        int left = 0 ; //adding 1st pointer to 0th index
        int right = nums.length -1; //adding 2nd pointer to last -1 index

        while(left <=right ){
            int midpoint = left + (right - left) /2; // calcualting midpoint
            if(nums[midpoint] == target){
                return midpoint;
            }else if (nums[midpoint]> target){
                right = midpoint -1; //moving to left in bynary search
            }else{
                left = midpoint +1;//moving to right in bynary search
            }
        }
        return left;
    }
}