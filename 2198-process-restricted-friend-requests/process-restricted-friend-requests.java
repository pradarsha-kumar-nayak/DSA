class Solution {
    int par[];
    int rank[];

    public int find(int x){
       if(par[x] ==x){
        return par[x];
       }

       return par[x]=find(par[x]);
    }

    public void union(int num1,int num2){
        int parA=find(num1);
        int parB=find(num2);

        if(rank[parA] == rank[parB]){
             par[parB]=parA;
             rank[parA]++;

        }else if(rank[parA] >rank[parB]){
               par[parB]=parA;
               rank[parA]++;

        }else{
              
               par[parA]=parB;
               rank[parB]++;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        par=new int[n];
        rank=new int[n];

        for(int i=0;i<n;i++){
            par[i]=i;
        }

        boolean ans[]=new boolean[requests.length];

        for(int i=0;i<requests.length;i++){

            int arr[]=requests[i];

            int fst=find(arr[0]);
            int sec=find(arr[1]);

            boolean chk=true;

            for(int j=0;j<restrictions.length;j++){
                 
                 int resarr[]=restrictions[j];
                 int resfst=find(resarr[0]);
                 int ressec=find(resarr[1]);

                 if((fst==resfst && sec==ressec) || (fst==ressec && sec==resfst)){
                    chk=false;
                    ans[i]=false;
                    break;
                 }
            }

            if(chk){
                ans[i]=true;
                union(fst,sec);
            }
        }


        return ans;


    }
}