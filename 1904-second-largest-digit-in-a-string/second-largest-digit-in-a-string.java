class Solution {
    public int secondHighest(String s) {
        
        int largest=-1;
        int seclargest=-1;

        for(char ch:s.toCharArray()){

            if(Character.isDigit(ch)){

                int num=ch-'0';

                if(num >largest){
                    seclargest=largest;
                    largest=num;
                }
                else if(num >seclargest &&  num <largest){
                    seclargest=num;
                }
            }
        }

        return seclargest;
    }
}