class Solution {
    int atMost(int []nums,int k)
    {
        int st=0,end=0,oc=0,ans=0;
        while(end<nums.length){
            if((nums[end]&1)==1) oc++;

            while(oc>k)
            {
                if((nums[st]&1)==1) oc--;
                st++;
            }
            ans+=end-st+1;
            end++;
        }
        return ans;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
}