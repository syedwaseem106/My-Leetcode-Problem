 //You must write an algorithm with O(log n) runtime complexity.
        //when ever u see O(log n)= bianary search

class Solution {
    public int[] searchRange(int[] nums, int target) {
       int [] result = new int [2]; //new int [2]; this is because we are returning 2 index 
       result [0] = findStartingIndex(nums, target);
       result [1] = findEndingIndex(nums, target);
       return result;
    }
    public int findStartingIndex(int [] nums, int target){// 2 method for finding the result
        int index =-1; // if we dont find result then we intialize the i index as -1;
        int start =0;
        int end = nums.length-1;
        while(start<= end){
            int midpoint  = start + (end - start)/2;
            if(nums[midpoint] >= target){
                end = midpoint -1;
            } else{
                start = midpoint +1;
            }

        
            if(nums[midpoint] == target) index = midpoint ;// applying logic to calcault and update it to index
            
        }

        return index;
    }
    public int findEndingIndex(int [] nums, int target){
        int index =-1;// if we dont find result then we intialize the i index as -1;
        int start =0;
        int end = nums.length-1;
        while(start<= end){
            int midpoint  = start + (end - start)/2;
            if(nums[midpoint] <= target ){
                start = midpoint +1;
            }else {
                end = midpoint-1;
            }

            if(nums[midpoint] == target) index = midpoint ;// applying logic to calcault and update it to index
        }
        return index;
        
    }
}