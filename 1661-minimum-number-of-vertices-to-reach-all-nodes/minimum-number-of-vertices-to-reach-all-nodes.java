class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
      
      HashSet<Integer>hs=new HashSet<>();

      for(int i=0;i<edges.size();i++){
        List<Integer>li=edges.get(i);
        hs.add(li.get(1));
      }

      List<Integer>ans=new ArrayList<>();
      for(int i=0;i<n;i++){
        if(!hs.contains(i)){
            ans.add(i);
        }
      }

      return ans;
    }
}