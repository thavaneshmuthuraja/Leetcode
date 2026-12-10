class Solution {
    public String minWindow(String s, String t) {
        int []arr=new int [128];
        Map<Character,Integer> mp2=new HashMap<>();
        int m=s.length(),n=t.length(),st=0,end=0,fz=0,reslen=Integer.MAX_VALUE;
        String res="";

        if(m<n) return "";
        for(int i=0;i<n;++i)
        {
            arr[(t.charAt(i))]++;
            mp2.put(t.charAt(i),mp2.getOrDefault(t.charAt(i),0)+1);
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
                if(reslen>s.substring(st,end+1).length()){
                    res=s.substring(st,end+1);
                    reslen=end-st+1;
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
        return res;
    }
}