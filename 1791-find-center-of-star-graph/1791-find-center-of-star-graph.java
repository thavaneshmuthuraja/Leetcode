class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> mp=new HashMap<>();

        for(int[]val:edges){
            int v1=val[0],v2=val[1];

            mp.put(v1,mp.getOrDefault(v1,0)+1);
            mp.put(v2,mp.getOrDefault(v2,0)+1);
        }
        int n=edges.length;
        for(int v:mp.keySet())
        {
            if(mp.get(v)==n) return v;
        }
        return -1;
    }
}