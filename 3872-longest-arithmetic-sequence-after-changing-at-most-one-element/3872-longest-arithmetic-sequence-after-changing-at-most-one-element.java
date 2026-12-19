class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length, ans = 2, dif = nums[0] - nums[1];

        int[] l = new int[n];

        int[] r = new int[n];

        l[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] - nums[i] == dif)
                l[i] = l[i - 1] + 1;
            else {
                dif = nums[i - 1] - nums[i];
                l[i] = 2;
            }
        }
        dif = nums[n - 2] - nums[n - 1];
        r[n - 1] = 1;
        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] - nums[i + 1] == dif)
                r[i] = r[i + 1] + 1;
            else {
                dif = nums[i] - nums[i + 1];
                r[i] = 2;
            }
        }

        for (int i = 1; i < n-1 ; i++) {
            ans = Math.max(ans, l[i - 1] + 1);
            ans = Math.max(ans, r[i + 1] + 1);

            int d = nums[i - 1] - nums[i + 1];
            if (d % 2 != 0)
                continue;
            d = d / 2;
            int le = (i >= 2 && d == nums[i - 2] - nums[i - 1]) ? l[i - 1] : 1;
            int ri = (i + 2 < n && d == nums[i + 1] - nums[i + 2]) ? r[i + 1] : 1;
            ans = Math.max(ans, le + 1 + ri);
        }
        ans = Math.max(ans, l[n-2] + 1);
        ans = Math.max(ans, r[1] + 1);
        return ans;
    }
}