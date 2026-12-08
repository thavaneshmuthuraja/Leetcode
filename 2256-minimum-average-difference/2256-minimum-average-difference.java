class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        int res=0;
        for(int i=0;i<n;++i)
        {
            sum+=nums[i];
        }
        long cur=0,ans=Long.MAX_VALUE;
        for(int i=0;i<n;++i)
        {
            cur+=nums[i];
            long diff=0;
            if(i==n-1) {
                    diff= cur/(i+1);
            }else 
                 diff=Math.abs((cur/(i+1))-(sum-cur)/(n-i-1));
            if(diff==0) return i;
            if(diff<ans)
            {
                ans=diff;
                res=i;
            }
        }
        return res;
    }
}