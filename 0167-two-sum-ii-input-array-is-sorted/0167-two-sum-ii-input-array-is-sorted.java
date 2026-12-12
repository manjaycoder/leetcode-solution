class Solution {
    public int[] twoSum(int[] nums, int target) {
       int left = 0;
       int right = nums.length-1;
       while(left<right){
        if(nums[left]+nums[right]>target){
            right=right-1;
        }else if((nums[left]+nums[right])<target){
            left=left+1;
        }else{
            return new int[]{left+1,right+1};
        }
       }
       return null;
    }
}