class Solution {
    public int secondHighest(String s) {
        int max=-1,smax=-1,n=s.length();

        for(char t:s.toCharArray())
        {
            if(Character.isDigit(t))
            {
                if(max==t-'0') continue;
                if(max<(t-'0'))
                {
                    smax=max;
                    max=t-'0';
                }else{
                    smax=Math.max(smax,t-'0');
                }
            }
        }
        return smax;

    }
}