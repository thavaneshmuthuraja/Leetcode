class Solution {
    public int largestRectangleArea(int[] heights) {
        int ans =0,curVal=0,n=heights.length,i=0;
        Stack<Integer> st=new Stack<>();
        while(i<=n)
        {
            curVal= i==n ? 0:heights[i];
            while(!st.isEmpty() && heights[st.peek()]>curVal)
            {
                int idx=st.pop();
                int h=heights[idx];
                int w=0;

                if(st.isEmpty()) w=i;
                else w=i-st.peek()-1;

                ans=Math.max(ans,h*w);
            } 
            st.push(i);
            i++;
        }
        return ans;
    }
}