class Solution {
    class pair{
        int fac;
        int cost;

        public pair(int fac,int cost){
           this.fac=fac;
           this.cost=cost;
        }
    }
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        HashMap<Integer,Integer>hm=new HashMap<>();
        int mincost=Integer.MAX_VALUE;

        for(int i=0;i<items.length;i++){
            int arr[]=items[i];
            hm.put(arr[0],hm.getOrDefault(arr[0],0)+1);
            mincost=Math.min(mincost,arr[1]);
        }

        int factfrq[]=new int[n+1];

        for(int f=1;f<=n;f++){
           
            for(int k=f;k<=n;k+=f){
                
                 factfrq[f]+=hm.getOrDefault(k,0);
            }
        }

        // pair helper[]=new pair[n];
        ArrayList<pair>ar=new ArrayList<>();

        for(int i=0;i<n;i++){

            int arr[]=items[i];

            int f=arr[0];
            int p=arr[1];

            int count=factfrq[f]-1;

            if(count >0 && p < mincost*2){
                ar.add(new pair(count,p));
            }
        }

        ar.sort((a,b)-> Integer.compare(a.cost,b.cost));

        int result=0;

        for(int i=0;i<ar.size();i++){
          
          pair p=ar.get(i);
          int k=Math.min(p.fac,budget/p.cost);

          result+=2*k;
          budget-=p.cost*k;

        }
       
       result+=budget/mincost;


       return result;


    }
}