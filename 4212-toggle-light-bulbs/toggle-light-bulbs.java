class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean blb[]=new boolean[101];

        for(int i=0;i<bulbs.size();i++){
            int idx=bulbs.get(i);
            blb[idx]=!blb[idx];
        }
        
        List<Integer>ans=new ArrayList<>();

        for(int i=0;i<blb.length;i++){

            if(blb[i]==true){
                ans.add(i);
            }
        }

        return ans;

    }
}