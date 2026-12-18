class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length,res=1;
        int []l=new int[n];
        int []r=new int[n];
        l[0]=1;
        for(int i=1;i<n;i++)
        {
            if(nums[i-1]<=nums[i]) l[i]=l[i-1]+1;
            else 
            l[i]=1;
        }

        r[n-1]=1;
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<=nums[i+1]) r[i]=r[i+1]+1;
            else r[i]=1;
        }

        for(int i=0;i<n;++i)
        {
            if(i>0) res=Math.max(res,l[i-1]+1); 
            if(i<n-1) res=Math.max(res,r[i+1]+1);
            if(i>0 && i<n-1 && nums[i-1]<=nums[i+1]) res=Math.max(res,l[i-1]+1+r[i+1]); 
        }
        return res;
    }
}