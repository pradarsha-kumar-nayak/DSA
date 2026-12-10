class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
      
        HashMap<Integer,Integer>index=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            index.put(nums[i],i);
        }

        // for(int i=0;i<operations.length;i++){
        //     int arr[]=operations[i];
        //     hm.put(arr[0],arr[1]);
        // }

        int ans[]=new int[nums.length];

        for(int i=0;i<operations.length;i++){

           int arr[]=operations[i];

           int idx=index.get(arr[0]);
           ans[idx]=arr[1];

           index.put(arr[1],idx);
        }

        for(int i=0;i<nums.length;i++){
            if(ans[i] ==0){
                ans[i]=nums[i];
            }
        }

        return ans;
    }
}