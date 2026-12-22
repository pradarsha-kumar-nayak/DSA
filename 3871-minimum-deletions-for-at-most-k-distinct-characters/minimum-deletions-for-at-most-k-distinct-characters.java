class Solution {
    public int minDeletion(String s, int k) {

       int freq[]=new int[26];
       int count=0;

       for(int i=0;i<s.length();i++){
           
           int idx=s.charAt(i)-'a';

           if(freq[idx]==0){
            count++;
           }

           freq[idx]++;
       } 

       if(count <= k){
        return 0;
       }

       int deletechar=count-k;

       PriorityQueue<Integer>pq=new PriorityQueue<>();

       for(int i=0;i<26;i++){
           
           if(freq[i] >0){
            pq.add(freq[i]);
           }
       }

       int ans=0;
       while(deletechar >0){
           
           int val=pq.remove();
           ans+=val;
           deletechar--;
       }

       return ans;
    }
}