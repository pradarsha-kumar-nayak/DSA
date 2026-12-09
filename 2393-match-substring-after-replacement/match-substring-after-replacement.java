class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,ArrayList<Character>>hm=new HashMap<>();
        int n=s.length();
        int m=sub.length();
        
        for(int i=0;i<mappings.length;i++){

            char arr[]=mappings[i];

            if(!hm.containsKey(arr[0])){
                hm.put(arr[0],new ArrayList<>());
            }
            hm.get(arr[0]).add(arr[1]);
        }


        for(int i=0;i<=n-m;i++){
            
            String str=s.substring(i,i+m);

            if(str.equals(sub)){
                return true;
            }

            char char1[]=str.toCharArray();
            char char2[]=sub.toCharArray();

            int j=0;
            int k=0;
            boolean valid=true;

            while(j<char1.length && k<char2.length){
                  
                  if(char1[j] == char2[k]){
                    j++;
                    k++;
                    continue;
                  }

                  if(!hm.containsKey(char2[k])){
                    valid=false;
                    break;
                  }

                    ArrayList<Character>ar=hm.get(char2[k]);
                    boolean valid2=false;
                    for(int l=0;l<ar.size();l++){
                        char2[k]=ar.get(l);

                        if(char1[j] == char2[k]){
                           j++;
                           k++;
                           valid2=true;
                           break;
                        }
                    }

                  if(valid2 ==false){
                    valid=false;
                    break;
                  }
            } 

            if(valid){
                return true;
            }
        }

        return false;
    }
}