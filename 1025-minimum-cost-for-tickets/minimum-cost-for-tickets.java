class Solution {
    int n;
    public int solve(int[] days, int[] costs,int i,int val,int dp[]){
        if(i==n){
            return 0;
        }

       

        if(val >days[i]){
            return solve(days,costs,i+1,val,dp);
        }

         if(dp[i] !=0-1){
            return dp[i];
        }

        int oneday=costs[0]+solve(days,costs,i+1,val,dp);
        int sevenday=costs[1]+solve(days,costs,i+1,days[i]+7,dp);
        int thrtyday=costs[2]+solve(days,costs,i+1,days[i]+30,dp);

        return dp[i]=Math.min(oneday,Math.min(sevenday,thrtyday));
    }
    public int mincostTickets(int[] days, int[] costs) {
        n=days.length;
        int dp[]=new int[366];
        Arrays.fill(dp,-1);
        return solve(days,costs,0,0,dp);
    }
}