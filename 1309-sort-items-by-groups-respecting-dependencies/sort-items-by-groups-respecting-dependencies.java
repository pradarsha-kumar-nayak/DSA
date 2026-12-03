class Solution {
    class edg{
        int src;
        int dst;

        public edg(int src,int dst){
            this.src=src;
            this.dst=dst;
        }
    }

    public void indexing(ArrayList<edg>graph[],int arr[]){

        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].size();j++){
                edg e=graph[i].get(j);
                arr[e.dst]++;
            }
        }
    }

    public ArrayList<Integer> Topo(ArrayList<edg>graph[]){

        int index[]=new int[graph.length];

        indexing(graph,index);

        ArrayList<Integer>ans=new ArrayList<>();

        Queue<Integer>q=new LinkedList<>();

        for(int i=0;i<index.length;i++){
            if(index[i]==0){
                q.add(i);
            }
           
        }

        while(!q.isEmpty()){

            int cur=q.remove();

            ans.add(cur);

            for(int i=0;i<graph[cur].size();i++){
                edg e=graph[cur].get(i);

                index[e.dst]--;
                if(index[e.dst] ==0){
                    q.add(e.dst);
                }
            }
        }

        return ans;


    }
    
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> Items) {

        ArrayList<edg>Itmgph[]=new ArrayList[n];;

        for(int i=0;i<n;i++){
            Itmgph[i]=new ArrayList<>();
        }

        for(int i=0;i<n;i++){

            for(int j=0;j<Items.get(i).size();j++){
                Itmgph[Items.get(i).get(j)].add(new edg(Items.get(i).get(j),i));
               
            }
        }

        ArrayList<Integer>itmTopo=Topo(Itmgph);

        if(itmTopo.size()!=n){
            return new int[0];
        }

        int maxgroup=-2;
        for(int i=0;i<group.length;i++){
           maxgroup= Math.max(maxgroup,group[i]);
        }

        for(int i=0;i<n;i++){
            if(group[i] == -1){
                maxgroup++;
                group[i]=maxgroup;
            }
        }

        ArrayList<edg>Groupgph[]=new ArrayList[maxgroup+1];

        for(int i=0;i<Groupgph.length;i++){
            Groupgph[i]=new ArrayList<>();
        }


        for(int i=0;i<n;i++){

            for(int j=0;j<Items.get(i).size();j++){
                int idxgp=group[i];
                int valugp=group[Items.get(i).get(j)];
                 if(idxgp!=valugp){   
                    Groupgph[valugp].add(new edg(valugp,idxgp));
                }
            }
        }

        ArrayList<Integer>grpTopo=Topo(Groupgph);

        if(grpTopo.size() !=maxgroup+1){
            return new int[0];
        }

        HashMap<Integer,ArrayList<Integer>>hm=new HashMap<>();

        for(int i=0;i<grpTopo.size();i++){
            hm.put(grpTopo.get(i),new ArrayList<>());
        }

        for(int i=0;i<n;i++){

            int gp=group[itmTopo.get(i)];
            hm.get(gp).add(itmTopo.get(i)); 

        }
        
        int ans[]=new int[n];
        int k=0;
        for(int i=0;i<grpTopo.size();i++){
            
            ArrayList<Integer>ar=hm.get(grpTopo.get(i));
            for(int j=0;j<ar.size();j++){
                ans[k]=ar.get(j);
                k++;
            }

        }

        
    return ans;

    }
}

