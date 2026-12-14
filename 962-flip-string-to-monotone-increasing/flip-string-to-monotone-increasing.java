class Solution {
    int dp[][];
    public int solve(String s,int idx,int prev){

        if(idx == s.length()){
            return 0;
        }
        
        if(dp[idx][prev] !=-1){
            return dp[idx][prev];
        }

        int flip=Integer.MAX_VALUE;
        int notflip=Integer.MAX_VALUE;

        if(s.charAt(idx) =='0'){

            if(prev ==0){
               flip=1+solve(s,idx+1,1);
               notflip=solve(s,idx+1,0);

            }else{
              flip=1+solve(s,idx+1,1);
            }

        }else{
            
            if(prev ==1){
              notflip=solve(s,idx+1,1);
            }else{
              
              flip=1+solve(s,idx+1,0);
              notflip=solve(s,idx+1,1);
            }
        }

        return dp[idx][prev]=Math.min(flip,notflip);
    }
    public int minFlipsMonoIncr(String s) {
        int n=s.length()+1;
        dp=new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(s,0,0);
    }
}