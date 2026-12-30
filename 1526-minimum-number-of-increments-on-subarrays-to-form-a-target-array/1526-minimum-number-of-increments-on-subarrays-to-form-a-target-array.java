class Solution {
    public int minNumberOperations(int[] t) {
        int prevOp=0,n=t.length,ans=t[0];
        for(int i=1;i<n;i++)
        {
            if(t[i]>t[i-1]){
                ans+=t[i]-t[i-1];
            }
        }

        return ans;

    }
}