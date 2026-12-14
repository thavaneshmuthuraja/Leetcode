class Solution {
    public long maxProduct(int[] nums) {
        long ans1 = 0, ans2 = 0, ans3 = 0;
        int n = nums.length;
        Arrays.sort(nums);

        ans1 = Math.abs((long)nums[0]) * Math.abs((long)nums[1]);
        ans2 = Math.abs((long)nums[n - 2]) * Math.abs((long)nums[n - 1]);
        ans3 = Math.abs((long)nums[0]) * Math.abs((long)nums[n - 1]);

        long res = Math.max(Math.max(ans1, ans2), ans3) * (long)100000;
        return res;
    }
}