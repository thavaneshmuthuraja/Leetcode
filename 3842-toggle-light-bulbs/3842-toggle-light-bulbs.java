class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
         int []arr=new int[101];

         for(int i=0;i<bulbs.size();i++)
         {
            int t=bulbs.get(i);
            if(arr[t]==1) arr[t]=0;
            else arr[t]=1;
         }

         for(int i=1;i<=100;i++)
         {

            if(arr[i]!=0)ans.add(i); 
         }
        return ans;
    }
}