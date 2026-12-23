class Solution {
    public long appealSum(String s) {
        int n=s.length();
        int prev[]=new int[26];
        long ans=0l;

        Arrays.fill(prev,-1);

        for(int i=0;i<n;i++){
            
            char ch=s.charAt(i);
            
            int previdx=prev[ch-'a'];

            int startsub=i-previdx;
            int endsub=n-i;

        
            prev[ch-'a']=i;

            ans+=(long)startsub*endsub;
        }

        return ans;
    }
}
