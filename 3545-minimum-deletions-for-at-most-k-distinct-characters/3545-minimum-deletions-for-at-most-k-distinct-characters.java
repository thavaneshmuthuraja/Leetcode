class Solution {
    public int minDeletion(String s, int k) {
        int []freq=new int [26];
        int ans=0;
        for(int i=0;i<s.length();++i) freq[s.charAt(i)-'a']++;
        Arrays.sort(freq);
        for(int i=25;freq[i]!=0;--i)
        {
            if(--k<0) ans+=freq[i];
        } 
        return ans;
    }
}