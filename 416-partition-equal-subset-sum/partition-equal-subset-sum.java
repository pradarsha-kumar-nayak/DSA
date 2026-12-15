class Solution {
    int dp[][];
    public boolean solve(int i, int tar, int nums[]){
        if(tar ==0){
            return true;
        }

        if(i == nums.length){
            return false;
        }

        if(dp[i][tar] !=-1){

            return (dp[i][tar]==0)?false:true;
        }

        if(nums[i] <= tar){
            boolean remove=solve(i+1,tar-nums[i],nums);
            boolean skip=solve(i+1,tar,nums);

            if(remove || skip){
                dp[i][tar]=1;
            }else{
                dp[i][tar]=0;
            }

            return remove || skip;
        }else{

             boolean res=solve(i+1,tar,nums);

             if(res){
                dp[i][tar]=1;
             }else{
                dp[i][tar]=0;
             }

            return res;
        }
    }
    public boolean canPartition(int[] nums) {
        int sum=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        if(sum %2 !=0){
            return false;
        }

        int tar=sum/2;

        dp=new int[nums.length][tar+1];

        for(int i=0;i<nums.length;i++){
            Arrays.fill(dp[i],-1);
        }

        return solve(0,tar,nums);
    }
}