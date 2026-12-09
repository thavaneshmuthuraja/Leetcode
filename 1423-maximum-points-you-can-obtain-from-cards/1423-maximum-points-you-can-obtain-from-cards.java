class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int ans=0,sum=0,l=0,val=0;

        for(int i=0;i<cardPoints.length-k;i++)
        {
            sum+=cardPoints[i];
            val+=cardPoints[i];
        }
        int r=cardPoints.length-k;
        ans=sum;
        while(r<cardPoints.length)
        {
            sum-=cardPoints[l++];
            sum+=cardPoints[r];
            val+=cardPoints[r++];
            ans=Math.min(ans,sum);
        }

        return val-ans;

    }
}