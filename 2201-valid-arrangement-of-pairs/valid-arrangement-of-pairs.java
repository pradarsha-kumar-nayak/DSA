class Solution {
    
    ArrayList<int[]>res=new ArrayList<>();
   
    public void solve(int st,HashMap<Integer,ArrayList<Integer>>graph){
       ArrayList<Integer>list=graph.get(st);

       if(list == null){
        return;
       }

       while(!list.isEmpty()){
          int dst=list.remove(list.size()-1);
          solve(dst,graph);
          res.add(new int[]{st,dst});
       }
    }
    public int[][] validArrangement(int[][] pairs) {
       HashMap<Integer,ArrayList<Integer>>graph=new HashMap<>();
       HashMap<Integer,Integer>indgree=new HashMap<>();
       HashMap<Integer,Integer>outdgree=new HashMap<>();

       for(int i=0;i<pairs.length;i++){
           
           int src=pairs[i][0];
           int dst=pairs[i][1];

           if(graph.containsKey(src)){
            graph.get(src).add(dst);
            outdgree.put(src,outdgree.getOrDefault(src,0)+1);
            indgree.put(dst,indgree.getOrDefault(dst,0)+1);
           }else{
            graph.put(src,new ArrayList<>());
            graph.get(src).add(dst);
            outdgree.put(src,outdgree.getOrDefault(src,0)+1);
            indgree.put(dst,indgree.getOrDefault(dst,0)+1);
           }
       }

       int start=-1;

       for(int k:outdgree.keySet()){
          
          int od=outdgree.get(k);

          int id=0;

          if(indgree.containsKey(k)){
            id=indgree.get(k);
          }

          int dif=od-id;
          if(dif==1){
            start=k;
          }
       }

       if(start ==-1){
         start=pairs[0][0];
       }

       solve(start,graph);
       int n=res.size();

       int ans[][]=new int[n][2];

       for(int i=0;i<n;i++){
        ans[i]=res.get(n-i-1);
       }


       return ans;

    }
}