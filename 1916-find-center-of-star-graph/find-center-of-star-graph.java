class Solution {
    
    public int findCenter(int[][] edges) {
       HashSet<Integer>hs=new HashSet<>();

       for(int i=0;i<2;i++){
           int arr[]=edges[i];
           
           if(hs.contains(arr[0])){
              return arr[0];
           }else{
              hs.add(arr[0]);
           }

           if(hs.contains(arr[1])){
             return arr[1];
           }else{
             hs.add(arr[1]);
           }
       }

       return 0;

    }
}