class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            mp.put(nums[i],i);
        }
        for(int arr[]:operations)
        {
            if(mp.containsKey(arr[0]))
            {
                int ind=mp.get(arr[0]);
                mp.remove(arr[0]);
                mp.put(arr[1],ind);
            }
        }

        for(int k:mp.keySet())
        {
            nums[mp.get(k)]=k;
        }
        return nums;
    }
}