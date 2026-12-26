class Solution {
    public int strStr(String h, String p) {
        int m=p.length(),i=1,len=0,n=h.length(),ans=Integer.MAX_VALUE;
        int []lps=new int [m];
        lps[0]=0;
        while(i<m)
        {
            if(p.charAt(i)==p.charAt(len))
            {
                len++;
                lps[i]=len;
                i++;
            }else {
                if(len==0)
                {
                    lps[i]=0;
                    i++;
                }else{
                    len=lps[len-1];
                }
            }
        }
        len=0;
        i=0;
        while(i<n)
        {
            if(len==m)
            {
                ans=Math.min(ans,i-m);
                len=lps[len-1];
            }
            else if(h.charAt(i)==p.charAt(len))
            {
                len++;
                i++;
            }else if(len==0) i++;
            else {
                    len=lps[len-1];
            }
        }
        if(len==m) ans=Math.min(ans,i-m);
        return ans==Integer.MAX_VALUE ? -1:ans;
    }
}