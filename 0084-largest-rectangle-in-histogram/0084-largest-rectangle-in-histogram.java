class Solution {
    public int largestRectangleArea(int[] h) {
        int n=h.length;
        Stack<Integer> st=new Stack<>();
        int [] pse=new int [n];
        int [] nse=new int [n];
        for(int i=0;i<n;i++)
        {
          while(!st.isEmpty() && h[st.peek()]>=h[i])
          {
            st.pop();
          }
          if(st.isEmpty())
          {
            pse[i]=-1;
          }else{
            pse[i]=st.peek();
          }
          st.push(i);
        }
        st.clear();
        for(int i=n-1;i>=0;i--)
        {
          while(!st.isEmpty() && h[st.peek()]>=h[i])
          {
            st.pop();
          }
          if(st.isEmpty())
          {
            nse[i]=n;
          }else{
            nse[i]=st.peek();
          }
            st.push(i);
          
        }

        int ans=0;
        for(int i=0;i<n;++i)
        {
            ans=Math.max(ans,(h[i]*(nse[i]-pse[i]-1)));
        }
        return ans;
    }
}