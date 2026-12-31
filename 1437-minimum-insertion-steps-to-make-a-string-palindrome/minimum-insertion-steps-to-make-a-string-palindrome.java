class Solution {
    int n;
    int dp[][];
    public int solve(int s,int e, String str){
        if(s==e || s>e){
            return 0;
        }

        if(dp[s][e] !=-1){
            return dp[s][e];
        }
         
        if(str.charAt(s) == str.charAt(e)){
           return dp[s][e]= solve(s+1,e-1,str);
        }else{
           int lft=1+solve(s,e-1,str);
           int rit=1+solve(s+1,e,str);

           return dp[s][e]= Math.min(lft,rit);
        }
    }
    public int minInsertions(String s) {
        
        n=s.length();
        dp=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,n-1,s);
    }
}