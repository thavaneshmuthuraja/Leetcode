class Solution {
    public int totalFruit(int[] nums) {
        Map<Integer,Integer> mp=new HashMap<>();
        int n=nums.length,st=0,end=0,ans=0;
        while(end<n)
        {
            mp.put(nums[end],mp.getOrDefault(nums[end],0)+1);
            while(mp.size()>2)
            {
                if(mp.get(nums[st])==1){
                    mp.remove(nums[st]);
                }else{
                    mp.put(nums[st],mp.get(nums[st])-1);
                }
                st++;
            }
            ans=Math.max(ans,end-st+1);
            end++;
        }
        return ans;
    }
}