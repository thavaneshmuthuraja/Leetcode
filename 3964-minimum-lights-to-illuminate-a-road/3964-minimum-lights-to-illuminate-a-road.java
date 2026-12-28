class Solution {
    public int minLights(int[] l) {
        int n=l.length,cnt=0;
        int [] dif=new int [n+2];

        for(int i=0;i<n;i++)
        {
            if(l[i]>0)
            {
                int st=Math.max(0,i-l[i]);
                int end=Math.min(n-1,i+l[i]);
                dif[st]+=l[i];
                dif[end+1]-=l[i];
            }
        }
        int s=0;
        for(int i=0;i<n;++i)
        {
            s+=dif[i];
            dif[i]=s;
        }

        for(int i=0;i<n;++i)
        {
            if(dif[i]==0){
                dif[i+1]=1;
                if(i+2<n){
                    dif[i+2]=1;
                }
                cnt++;
            }
        }
        return cnt;
    }
}