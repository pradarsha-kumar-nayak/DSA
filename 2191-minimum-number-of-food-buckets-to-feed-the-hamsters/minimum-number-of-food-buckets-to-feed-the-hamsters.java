class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        char chararr[]=hamsters.toCharArray();

        for(int i=0;i<n;i++){

            if(chararr[i]=='H'){

                if((i-1 <0 || chararr[i-1]=='H')&& (i+1 >=n || chararr[i+1]=='H')){
                    return -1;
                }

                if(i-1>=0 && chararr[i-1]=='F'){
                    continue;
                }

                if(i+1 <n && chararr[i+1] =='.'){
                    chararr[i+1]='F';
                    continue;
                }

                if(i-1 >=0 && chararr[i-1]=='.'){
                    chararr[i-1]='F';
                }
            }
        }

        int ans=0;

        for(int i=0;i<n;i++){
            if(chararr[i]=='F'){
                ans++;
            }
        }

        return ans;
    }
}