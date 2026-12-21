class Solution {
    public int maxSubArray(int[] nums) {
        int ans=nums[0],curSum=nums[0];
        for(int i=1;i<nums.length;++i)
        {
            curSum+=nums[i];
            if(curSum<nums[i])
            {
                curSum=nums[i];
            }
            ans=Math.max(ans,curSum);
        }
        return ans;
    }
}