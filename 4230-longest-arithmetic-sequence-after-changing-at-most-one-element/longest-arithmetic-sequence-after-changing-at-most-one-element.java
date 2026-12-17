class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int result=3;
        int len=2;
        for(int i=2;i<n;i++){

            if(nums[i]-nums[i-1] == nums[i-1]-nums[i-2]){
                len++;
            }else{
                len=2;
            }

            result=Math.max(result,Math.min(n,len+1));
        }

        for(int i=1;i<n-1;i++){
            
            int dif=nums[i+1]-nums[i-1];

            if(dif %2 !=0){
                continue;
            }

            int d=dif/2;

            if(nums[i-1]+d == nums[i]){
                continue;
            }

            //left
            int lft=0;
            for(int j=i-1;j>0 && nums[j]-nums[j-1] == d;j--){
                lft++;
            }

            //right

            int rit=0;
            for(int j=i+1;j<n-1 && nums[j+1]-nums[j] == d;j++){
                rit++;
            }

            result =Math.max(result,lft+rit+3);
        }

        return result;
    }
}