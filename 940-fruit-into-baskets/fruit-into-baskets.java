class Solution {
    public int totalFruit(int[] fruits) {
        if(fruits.length <=2){
            return fruits.length;
        }
        
        HashMap<Integer,Integer>hm=new HashMap<>();

        int l=0;
        int maxlen=Integer.MIN_VALUE;

        for(int i=0;i<fruits.length;i++){
            hm.put(fruits[i],hm.getOrDefault(fruits[i],0)+1);

            while(hm.size() >2){
                  
                  hm.put(fruits[l],hm.getOrDefault(fruits[l],0)-1);

                  if(hm.get(fruits[l]) ==0){
                    hm.remove(fruits[l]);
                  }

                  l++;
            }

            maxlen=Math.max(maxlen,i-l+1);
        }

        return maxlen;
        
    }
}