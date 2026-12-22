class Solution {
    public boolean check(int[] nums) {
        int cnt=0,n=nums.length;
        for(int i=0;i<nums.length-1;++i){
            if(nums[i]>nums[i+1]){
                if(nums[0]<nums[n-1])  return false;
                cnt++;
            }
            
           
        }
        return cnt<=1 ? true:false;
    }
}