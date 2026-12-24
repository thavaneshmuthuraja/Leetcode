class Solution {
    public int firstMissingPositive(int[] nums) {
        int i=0,n=nums.length;

        while(i<n)
        {
            int crt=nums[i]-1;
            if(nums[i]>0 && nums[i]<=n && nums[i]!=nums[crt])
            {
                int t=nums[i];
                nums[i]=nums[crt];
                nums[crt]=t;
            }
            else i++;
        }
        for(i=0;i<n;i++)
        {
            if(nums[i]!=i+1) return i+1;
        }
        return n+1;
    }
}