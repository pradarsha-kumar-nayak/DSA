class Solution {
    public int longestSubarray(int[] nums) {
        
        int n=nums.length;

        int i=0;
        int maxlen=1;
        int prevlen=0;

        while(i <n){

            int j=i+1;

            while(j<n && nums[j]>=nums[j-1] ){
                j++;
            }

            int len=j-i;
            maxlen=Math.max(maxlen,len+1);

            boolean fstchng=(i-2 >=0  && nums[i-2] <= nums[i]);
            boolean secchng=(i-1 >=0 && i+1 <n && nums[i+1] >= nums[i-1] );

            if(fstchng || secchng){
                maxlen=Math.max(maxlen,prevlen+len);
            }
            
            prevlen=len;
            i=j;

        }

        return (maxlen>n)?maxlen-1:maxlen;
    }
}