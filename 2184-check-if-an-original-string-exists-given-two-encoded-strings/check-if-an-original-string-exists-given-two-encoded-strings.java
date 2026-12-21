class Solution {
    int s1l;
    int s2l;

    HashMap<String,Boolean>dp=new HashMap<>();
    public boolean solve(int i,int j,int dif,String s1, String s2){
        if(i==s1l && j== s2l && dif==0){
            return true;
        }

        if(dp.containsKey(i+"_"+j+"_"+dif)){
            return dp.get(i+"_"+j+"_"+dif);
        }

        if(i <s1l && Character.isDigit(s1.charAt(i))){
            int num=0;

            for(int k=i;k<s1l && k<i+3 && Character.isDigit(s1.charAt(k));k++){

                int n=s1.charAt(k)-'0';
                num=num*10+n;

                if(solve(k+1,j,dif+num,s1,s2)){
                    dp.put(i+"_"+j+"_"+dif,true);
                     return true;
                  }
            }
        }

        if(j <s2l && Character.isDigit(s2.charAt(j))){
            int num=0;

            for(int k=j;k<s2l && k<j+3 && Character.isDigit(s2.charAt(k));k++){

                int n=s2.charAt(k)-'0';
                num=num*10+n;
                if(solve(i,k+1,dif-num,s1,s2)){
                   dp.put(i+"_"+j+"_"+dif,true);
                   return true;
                 }
            }
        }

        if(dif >0 && j<s2l && Character.isLetter(s2.charAt(j))){
            boolean ans=solve(i,j+1,dif-1,s1,s2);
            dp.put(i+"_"+j+"_"+dif,ans);
           return ans;
        }

        if(dif <0 && i<s1l && Character.isLetter(s1.charAt(i))){
            boolean ans=solve(i+1,j,dif+1,s1,s2);
             dp.put(i+"_"+j+"_"+dif,ans);
           return ans;
        }

        if(dif ==0 && i<s1l && j<s2l && Character.isLetter(s2.charAt(j)) && Character.isLetter(s1.charAt(i))){

            if(s1.charAt(i) == s2.charAt(j)){
                boolean ans=solve(i+1,j+1,dif,s1,s2);
                 dp.put(i+"_"+j+"_"+dif,ans);
               return ans;
            }
        }

        return false;
    }
    public boolean possiblyEquals(String s1, String s2) {
        s1l=s1.length();
        s2l=s2.length();
        return solve(0,0,0,s1,s2);
    }
}