class Solution {
    int [][]dir={{1,0},{0,1},{-1,0},{0,-1}};
    public void helper(int r,int c,int [][]land,boolean [][]vis,ArrayList<Integer>temp)
    
    {
        for(int i=0;i<4;++i)
        {
            int nr=r+dir[i][0];
            int nc=c+dir[i][1];

            if(nr>=0 && nr<land.length && nc>=0 && nc<land[0].length && !vis[nr][nc] && land[nr][nc]==1){
                temp.set(2,Math.max(temp.get(2),nr));
                temp.set(3,Math.max(temp.get(3),nc));
                vis[nr][nc]=true;
                helper(nr,nc,land,vis,temp);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        int n=land.length,m=land[0].length;
        boolean[] []vis=new boolean [n][m];
        for(int i=0;i<n;++i)
        {
            for(int j=0;j<m;++j)
            {
                if(land[i][j]==1 && !vis[i][j])
                {
                    vis[i][j]=true;
                    ArrayList<Integer> t=new ArrayList<>(Arrays.asList(0,0,0,0));
                    t.set(0,i);
                    t.set(1,j);
                    helper(i,j,land,vis,t);
                    t.set(2,Math.max(t.get(2),i));
                    t.set(3,Math.max(t.get(3),j));
                    ans.add(t);
                }
            }
        } 

        int [][] res=new int [ans.size()][4];
        for(int i=0;i<res.length;++i)
        {
            for(int j=0;j<4;++j)
            {
                res[i][j]=ans.get(i).get(j);
            }
        }
        return res;

    }
}