class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int []l=new int [n];
        int []r=new int[n];
        int m1=height[0],m2=height[n-1];
        int j=n-1;
        for(int i=0;i<n;i++)
        {
            m1=Math.max(height[i],m1);
            l[i]=m1;
            m2=Math.max(height[j],m2);
            r[j]=m2;
            j--;

        }
        int ans=0;
        for(int i=0;i<n;i++)
        {
            ans+=Math.min(l[i],r[i])-height[i];
        }
        return ans;
    }
}