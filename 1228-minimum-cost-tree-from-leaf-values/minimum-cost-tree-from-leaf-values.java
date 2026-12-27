class Solution {
    
    public int findMax(int i,int j,int arr[]){

        int max=Integer.MIN_VALUE;

        for(int k=i;k<=j;k++){
            max=Math.max(max,arr[k]);
        }

        return max;
    }

    int dp[][];
    public int solve(int i,int j,int arr[]){
        if(i==j){
            return 0;
        }

        if(dp[i][j] !=-1){
            return dp[i][j];
        }
        
        int min=Integer.MAX_VALUE;
        for(int l=i;l<j;l++){

            int lftmax=findMax(i,l,arr);
            int ritmax=findMax(l+1,j,arr);

            int curval=lftmax*ritmax + solve(i,l,arr)+solve(l+1,j,arr);

            min=Math.min(min,curval);
        }

        return dp[i][j]=min;
    }
    public int mctFromLeafValues(int[] arr) {
       
        int n=arr.length; 

         dp=new int[n][n];
         for(int i=0;i<arr.length;i++){
            Arrays.fill(dp[i],-1);
         }
        return solve(0,n-1,arr);
    }
}