class Solution {
    public int largestRectangleArea(int[] h) {
        int n=h.length,ans=0;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<=n;++i)
        {
            int cur=(i==n) ? 0:h[i];

            while(!st.isEmpty() && h[st.peek()]>cur)
            {
                int hei=h[st.pop()];
                int wid=0;
                if(st.isEmpty()) wid=i;
                else {
                    wid=i-st.peek()-1;
                }
                ans=Math.max(ans,hei*wid);
            }
            st.push(i);
        }
        return ans;
    }
}