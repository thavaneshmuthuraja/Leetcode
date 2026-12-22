class Solution {
    public int maxSubarraySumCircular(int[] nums) {
      int n=nums.length,curmin=0,curmax=0,maxVal=nums[0],minVal=nums[0],tot=0;

        

        for(int i=0;i<n;++i){
            curmax+=nums[i];
            if(curmax<nums[i]){
                curmax=nums[i];
            }
            maxVal=Math.max(maxVal,curmax);
            curmin+=nums[i];
            if(curmin>nums[i]){
                curmin=nums[i];
            }
            minVal=Math.min(minVal,curmin);
            tot+=nums[i];
        }
        if(maxVal<0) return maxVal;

        return Math.max(maxVal,tot-minVal);


    }
}