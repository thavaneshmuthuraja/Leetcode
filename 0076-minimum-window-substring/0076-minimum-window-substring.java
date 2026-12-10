class Solution {
    public String minWindow(String s, String t) {
        int []arr=new int [128];
        int m=s.length(),n=t.length(),st=0,end=0,fz=0,reslen=Integer.MAX_VALUE,stindex=0;

        if(m<n) return "";
        for(int i=0;i<n;++i)
        {
            arr[(t.charAt(i))]++;
        }

        while(end<m)
        {
            char cur=s.charAt(end);
            if(arr[cur]>0)
            {
                fz++;
            }
            arr[cur]--;
            while(fz==t.length())
            {
                if(reslen>end-st+1){
                    reslen=end-st+1;
                    stindex=st;
                }
                char temp=s.charAt(st);
                arr[temp]++;
                if(arr[temp]>0) {
                    fz--;
                }
                st++;
            }

            end++;

        }
        return reslen == Integer.MAX_VALUE ? "" :
       s.substring(stindex, stindex + reslen);
    }
}