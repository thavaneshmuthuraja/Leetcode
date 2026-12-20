class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int ptr=0;
        int n=s.length();
        for(int i=0;i<words.length;++i)
        {
            int j=0;
            for(j=0;j<words[i].length();++j){
                if(ptr==s.length()) return false;
                if(s.charAt(ptr++)!=words[i].charAt(j)) return false;
            }
            if(ptr==s.length()) break;
        }
        return ptr==n ? true : false;
    }
}