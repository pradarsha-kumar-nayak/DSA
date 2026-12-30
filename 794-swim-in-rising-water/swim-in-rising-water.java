class Solution {
    int n;
    int ans=-1;
    public boolean solve(int r, int c,int lmt,int[][] grid,boolean vis[][]){
       
       if(r == n-1 && c== n-1){
        ans=Math.max(ans,grid[r][c]);
        return true;
       }
       
       if(grid[r][c] > lmt){
        return false;
       }

       vis[r][c]=true;

       //lft

       if(c-1 >=0 && !vis[r][c-1] && grid[r][c-1] <=lmt && solve(r,c-1,lmt,grid,vis)){
          ans=Math.max(ans,grid[r][c]);
          return true;
       }

       //rit 

       if(c+1 <n && !vis[r][c+1] && grid[r][c+1] <=lmt && solve(r,c+1,lmt,grid,vis)){
         ans=Math.max(ans,grid[r][c]);
          return true;
       }

       //top

       if(r-1 >=0 && !vis[r-1][c] && grid[r-1][c] <=lmt && solve(r-1,c,lmt,grid,vis)){
         ans=Math.max(ans,grid[r][c]);
         return true;
       }

       //down

       if(r+1 <n && !vis[r+1][c] && grid[r+1][c] <=lmt && solve(r+1,c,lmt,grid,vis)){
         ans=Math.max(ans,grid[r][c]);
          return true;
       }

       return false;
    }
    public int BinarySearch(int min,int max,int[][] grid){
        int res=max;

        while(min <= max){
            
            int mid=(max+min)/2;
            ans=-1;
            boolean vis[][]=new boolean[n][n];
            if(solve(0,0,mid,grid,vis)){
                res=ans;
                max=mid-1;
            }else{
                min=mid+1;
            }
            
        }
        return res;
    }
    public int swimInWater(int[][] grid) {
        
        int max=Integer.MIN_VALUE;
        n=grid.length;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                max=Math.max(grid[i][j],max);
            }
        }

        return BinarySearch(0,max,grid);
        
    }
}