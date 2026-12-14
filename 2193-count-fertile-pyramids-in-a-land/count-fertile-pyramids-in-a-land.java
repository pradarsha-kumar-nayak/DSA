class Solution {
    int n;
    int m;

    public int calculate(int mat[][]){

        int anssum=0;
         for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j] >1){
                   anssum+=mat[i][j]-1;
                }
            }
        }

        return anssum;

    }
    public int solve(int mat[][],int i,int j){
        
        if(mat[i][j] >1){
            return mat[i][j];
        }

        int lft=0;
        int rit=0;

        if(i+1 <n && j-1 >=0 && j+1 <m && mat[i+1][j] >0 && mat[i+1][j-1] >0 && mat[i+1][j+1]>0){

            lft=solve(mat,i+1,j-1);
            rit=solve(mat,i+1,j+1);
        } 

        return mat[i][j]=Math.min(lft,rit)+1;
    }
    public int countPyramids(int[][] grid) {
        n=grid.length;
        m=grid[0].length;

        int reverse[][]=new int[n][m];

        for(int i=n-1;i>=0;i--){
           reverse[i]=grid[n-1-i].clone();
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(grid[i][j] ==1){

                    solve(grid,i,j);
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(reverse[i][j] ==1){

                    solve(reverse,i,j);
                }
            }
        }

        int pyramid=calculate(grid);
        int revpyramid=calculate(reverse);;

        return pyramid+revpyramid;
    }
}