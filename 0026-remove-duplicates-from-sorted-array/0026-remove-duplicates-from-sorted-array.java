class Solution {
    public int removeDuplicates(int[] nums) {
        int ptr=0,val=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;++i)
        {
            if(val!=nums[i]){
                val=nums[i];
                nums[ptr++]=val;
            }
        }
        return ptr;
    }
}