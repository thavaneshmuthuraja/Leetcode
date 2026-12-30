class Solution {
    public int minNumberOperations(int[] t) {
        int prevOp=0,n=t.length,ans=0;
        for(int i=0;i<n;i++)
        {
            if(prevOp<=t[i]){
                int v=(t[i]-prevOp);
                prevOp+=v;
                ans+=v;
            }else{
                prevOp=t[i];
            }
        }

        return ans;

    }
}