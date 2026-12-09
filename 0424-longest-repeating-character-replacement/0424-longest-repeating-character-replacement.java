class Solution {
    public int characterReplacement(String s, int k) {
        int st=0,end=0,mlen=0,mfreq=0;
        int []freq=new int [26];

        while(end<s.length())
        {
            char cur=s.charAt(end);
            freq[cur-'A']++;
            mfreq=Math.max(mfreq,freq[cur-'A']);

            while(end-st+1 -mfreq> k)
            {
                freq[s.charAt(st)-'A']--;
                mfreq=0;
                for(int i=0;i<26;++i)
                {
                    mfreq=Math.max(mfreq,freq[i]);
                }
                st++;
            }
            mlen=Math.max(mlen,end-st+1);
            end++;
        }
        return mlen;
    }
}