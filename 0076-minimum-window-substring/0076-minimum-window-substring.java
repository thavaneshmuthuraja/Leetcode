class Solution {
    public String minWindow(String s, String t) {
        Map<Character,Integer> mp1=new HashMap<>();
        Map<Character,Integer> mp2=new HashMap<>();
        int m=s.length(),n=t.length(),st=0,end=0,fz=0,reslen=Integer.MAX_VALUE;
        String res="";

        if(m<n) return "";
        for(int i=0;i<n;++i)
        {
            mp1.put(t.charAt(i),mp1.getOrDefault(t.charAt(i),0)+1);
            mp2.put(t.charAt(i),mp2.getOrDefault(t.charAt(i),0)+1);
        }

        while(end<m)
        {
            char cur=s.charAt(end);
            if(mp1.containsKey(cur))
            {
                if(mp2.get(cur)==1) fz++;
                mp2.put(cur,mp2.get(cur)-1);
            }
            while(fz==mp1.size())
            {
                //System.out.println(s.substring(st,end+1));
                if(reslen>s.substring(st,end+1).length()){
                    res=s.substring(st,end+1);
                    reslen=end-st+1;
                }
                char temp=s.charAt(st);
                if(mp1.containsKey(temp)) {
                    if(mp2.get(temp)==0) fz--;
                    mp2.put(temp,mp2.get(temp)+1);
                }
                st++;
            }

            end++;

        }
        return res;
    }
}