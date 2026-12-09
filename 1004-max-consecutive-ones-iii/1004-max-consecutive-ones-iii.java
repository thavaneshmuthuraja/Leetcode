class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length,st=0,end=0,cz=0,ans=0;

        while(end<nums.length)
        {
            if(nums[end]==0) cz++;
            while(cz>k)
            {
                if(nums[st]==0) cz--;
                st++;
            }
            ans=Math.max(ans,end-st+1);
            end++;
        }
        return ans;
        
    }
}