class Solution {
    class edg{
        int src;
        int dst;
        int wt;

        public edg(int src,int dst, int wt){
            this.src=src;
            this.dst=dst;
            this.wt=wt;
        }
    }

    public void dfs(int s,int lmt,ArrayList<edg>graph[], boolean vis[]){
       vis[s]=true;

      
       for(int i=0;i<graph[s].size();i++){
           
           edg e=graph[s].get(i);

           if(e.wt <= lmt && !vis[e.dst]){
              dfs(e.dst,lmt,graph,vis);
           }
       }

    }
    public boolean checkValid(int lmt,ArrayList<edg>graph[],int n){
       
        boolean vis[]=new boolean[n];
        
        dfs(0,lmt,graph,vis);

        for(int i=1;i<n;i++){
            if(vis[i] ==false){
                return false;
            }
        }

        return true;
    }

    public int BinarySearch(int fst,int lst,ArrayList<edg>graph[],int n){
        int res=-1;

        while(fst <= lst){

            int mid=(fst+lst)/2;

            if(checkValid(mid,graph,n)){
                res=mid;
                lst=mid-1;
            }else{
                fst=mid+1;
            }
        }

        return res;
    }
    public int minMaxWeight(int n, int[][] edges, int threshold) {
        // HashMap<Integer,Integer>hm=new HashMap<>();
        int maxwt=0;
        for(int i=0;i<edges.length;i++){
            int arr[]=edges[i];
            maxwt=Math.max(maxwt,arr[2]);
            // hm.put(arr[0],hm.getOrDefault(arr[0],0)+1);
        }

        // for(Integer k:hm.keySet()){
        //     if(hm.get(k) >threshold){
        //         return -1;
        //     }
        // }

        ArrayList<edg>graph[]=new ArrayList[n];

        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }

        for(int i=0;i<edges.length;i++){
             int arr[]=edges[i];

             graph[arr[1]].add(new edg(arr[1],arr[0],arr[2]));

        }

        return BinarySearch(1,maxwt,graph,n);
        
      
    }
}