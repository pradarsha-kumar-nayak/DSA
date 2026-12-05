class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(!st.isEmpty() && ((c=='z' && st.peek()=='a')||(c=='a' && st.peek()=='z'))  ){
                st.pop();
                continue;

            }

            int peekidx=0;
            int curidx=c-'a';

            if(!st.isEmpty()){
                peekidx=st.peek()-'a';
            }

            if(!st.isEmpty() && (peekidx+1 ==curidx || peekidx==curidx+1 )){
                st.pop();
            }else{
                st.push(c);
            }


        }

        StringBuilder sb=new StringBuilder();

        int sz=st.size();

        for(int i=0;i<sz;i++){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}