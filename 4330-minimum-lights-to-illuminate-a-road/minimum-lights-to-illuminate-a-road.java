class Solution {
    public int minLights(int[] lights) {
        
        int n= lights.length;

        int prifix[]=new int[n];
        int sufix[]=new int[n];
        
        int prevlit=0;
        for(int i=0;i<n;i++){
            
            if(lights[i] >0){

                int lit=lights[i]+1;

                if(lit >prevlit){
                  
                  int dif=lit-prevlit;
                  prevlit+=dif;
                  prifix[i]=prevlit;
                  prevlit-=1;

                }else{
                    prifix[i]=prevlit;
                    prevlit-=1;
                }

                continue;
            }

            if(prevlit >0){
                prifix[i]=prevlit;
                prevlit-=1;
            }
        }

        int nxtlit=0;

        for(int i=n-1;i>=0;i--){

             if(lights[i] >0){

                int lit=lights[i]+1;

                if(lit > nxtlit){
                  
                  int dif=lit-nxtlit;
                  nxtlit+=dif;
                  sufix[i]=nxtlit;
                  nxtlit-=1;

                }else{
                    sufix[i]=nxtlit;
                    nxtlit-=1;
                }

                continue;
            }

            if(nxtlit >0){
                sufix[i]=nxtlit;
                nxtlit-=1;
            }
        }

        boolean notLight[]=new boolean[n];

        for(int i=0;i<n;i++){

            if(prifix[i] >0 || sufix[i]>0){
                notLight[i]=true;
            }
        }

        int ans=0;

        for(int i=0;i<n;i++){

            if(notLight[i] ==false){

                if(i+1 <n && notLight[i+1]==false){
                  
                  notLight[i]=true;
                  notLight[i+1]=true;

                  if(i+2 <n){
                    notLight[i+2]=true;
                    i=i+2;
                  }

                  ans++;

                }else{
                    ans++;
                }
            }
        }

        return ans;
    }
}