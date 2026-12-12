class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        int absArray[]=new int[n];

        for(int i=0;i<nums.length;i++){
            absArray[i]=Math.abs(nums[i]);
        }

        int lar=Integer.MIN_VALUE;
        int seclar=Integer.MIN_VALUE;
        int laridx=-1;
       

        for(int i=0;i<n;i++){

            if(absArray[i] >lar){
                seclar=lar;
                lar=absArray[i];
                laridx=i;
            }
        }

        for(int i=0;i<n;i++){

            if(absArray[i]>seclar && absArray[i]<=lar && i!=laridx ){
                seclar=absArray[i];
            }
        }

        long ans=(long)lar*seclar*100000;

        return ans;
    }
}