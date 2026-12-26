class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
         int []arr=new int[101];

         for(int i=0;i<bulbs.size();i++)
         {
            int t=bulbs.get(i);
            arr[t]++;
         }

         for(int i=1;i<=100;i++)
         {

            if((arr[i]&1)==1)ans.add(i); 
         }
        return ans;
    }
}