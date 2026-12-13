class Solution {
    public String replaceDigits(String s) {
        char charr[]=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
             charr[i]=(char)(charr[i-1]+(charr[i]-'0'));
        }

        return new String(charr);
    }
}