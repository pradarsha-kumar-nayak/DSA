class Solution {
    int rank[];
    int par[];
    public int find(int x){
        if(par[x] ==x){
            return par[x];
        }

        return par[x]=find(par[x]);
    }

    public void union(int A,int B){

        int parA=find(A);
        int parB=find(B);

        if(rank[parA] == rank[parB]){
            par[parB]=parA;
            rank[parA]++;
        }
        else if(rank[parA] > rank[parB]){
            par[parB]=parA;
            
        }else{
            par[parA]=parB;
            
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
         par=new int[n];
         rank=new int[n];
        for(int i=0;i<n;i++){
            par[i]=i;
        }

        for(int i=0;i<pairs.size();i++){
            List<Integer>li=pairs.get(i);
            union(li.get(0),li.get(1));
        }

        HashMap<Integer,ArrayList<Integer>>hm=new HashMap<>();

        for(int i=0;i<n;i++){
            hm.put(i,new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            int parent=find(i);
            hm.get(parent).add(i);
        }

        StringBuilder sb=new StringBuilder();

        char arr[]=new char[n];

        for(Integer k:hm.keySet()){
            ArrayList<Integer>ar=hm.get(k);

            char chararr[]=new char[ar.size()];

            for(int j=0;j<ar.size();j++){
                chararr[j]=s.charAt(ar.get(j));
            }

            Arrays.sort(chararr);

            for(int i=0;i<ar.size();i++){
                arr[ar.get(i)]=chararr[i];
            }
        }

        for(int i=0;i<n;i++){
            sb.append(arr[i]);
        }

        return sb.toString();


    }
}