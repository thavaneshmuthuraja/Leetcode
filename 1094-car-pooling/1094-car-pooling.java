class Solution {
    public boolean carPooling(int[][] trips, int cap) {
        int [] dif=new int[1001];
        for(int [] val:trips)
        {
            int pas=val[0],st=val[1],end=val[2];
            dif[st]+=pas;
            dif[end]-=pas;

        }
        int s=0;
        for(int v:dif) {
            s+=v;
            if(s>cap) return false;
        }
        return true;
    }
}