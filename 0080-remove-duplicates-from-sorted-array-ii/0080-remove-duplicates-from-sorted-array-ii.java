class Solution {
    public int removeDuplicates(int[] nums) {
        int start = 2;

        for(int i = 2;i<nums.length;i++){
            if(nums[i] !=nums[start-2]){
                nums[start++] = nums[i];
            }
        }

        return start;
    }
}