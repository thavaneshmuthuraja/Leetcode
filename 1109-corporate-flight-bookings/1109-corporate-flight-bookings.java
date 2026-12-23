class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int []dif=new int[n];

        for(int []val : bookings)
        {
            int l=val[0]-1;
            int r=val[1]-1;
            dif[l]+=val[2];
            if(r+1<n) dif[r+1]-=val[2];
        }
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=dif[i];
            dif[i]=sum;
        }
        return dif;
    }
}