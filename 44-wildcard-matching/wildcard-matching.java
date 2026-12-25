class Solution {
    int n;
    int m;
    int dp[][];
    public boolean solve(int i,int j,String s, String p){
        if(i==n && j==m){
            return true;
        }

        if(j==m){
            return false;
        }

        if(dp[i][j] !=-1){
            return (dp[i][j]==1)?true:false;
        }



        if(p.charAt(j) =='*'){
            
           boolean ans=solve(i,j+1,s,p) || (i<n && solve(i+1,j,s,p));
           dp[i][j]=(ans == true)?1:0;
           return ans;
        }else if(i>=n){
            return false;
        }
        else if(p.charAt(j)=='?'){
            boolean ans=solve(i+1,j+1,s,p);
            dp[i][j]=(ans == true)?1:0;
            return ans;

        }else if(p.charAt(j)==s.charAt(i)){
            boolean ans=solve(i+1,j+1,s,p);
            dp[i][j]=(ans == true)?1:0;
            return ans;
        }

        return false;
    }
    public boolean isMatch(String s, String p) {
        n=s.length();
        m=p.length();

        dp=new int[n+1][m+1];

        for(int i=0;i<n+1;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,0,s,p);
    }
}