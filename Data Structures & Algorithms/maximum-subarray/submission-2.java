class Solution {
    public int maxSubArray(int[] nums) {
        int currmax=nums[0];
        int maxmax=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            currmax=Math.max(nums[i],currmax+nums[i]);
            maxmax=Math.max(currmax,maxmax);
        }
        return maxmax;
    }
}
