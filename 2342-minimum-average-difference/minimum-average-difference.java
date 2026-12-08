class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;

        long prifix[]=new long[n];
        long sufix[]=new long[n];

        prifix[0]=nums[0];
        sufix[n-1]=nums[n-1];

        for(int i=1;i<n;i++){
            prifix[i]=prifix[i-1]+nums[i];
        }

        for(int i=n-2;i>=0;i--){
            sufix[i]=sufix[i+1]+nums[i];
        }
        
        long ansdif=Long.MAX_VALUE;
        int ansidx=0;
        for(int i=0;i<n;i++){
            long psum=prifix[i];
            int plen=i+1;

            long pavg=psum/plen;
            long savg=0;

            if(i!=n-1){
                 long ssum=sufix[i+1];
                 int slen=n-i-1;

                 savg=ssum/slen;
            }

            long res=Math.abs(pavg-savg);

            if(res <ansdif){
                ansidx=i;
                ansdif=res;
            }
        }
       
       return ansidx;

    }
}