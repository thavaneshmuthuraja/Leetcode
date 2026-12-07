class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder  str= new StringBuilder(hamsters);
        int ans=0;
        for(int i=0;i<str.length();i++)
        {
            char cur=str.charAt(i);
            if(cur=='H')
            {
                char b='*',f='*';
                if(i-1>=0){
                    b=str.charAt(i-1);
                }
                if(i+1<str.length())
                {
                    f=str.charAt(i+1);
                }
                if(b=='f') continue;
                else  if(f!='*' && f!='H') {str.setCharAt(i+1,'f');ans++;}
                else if(b!='*' && b!='H') {str.setCharAt(i-1,'f'); ans++;}
                else return -1;
            }
            
        }
        return ans;
    }
}