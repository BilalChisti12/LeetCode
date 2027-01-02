class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secMax = -1;
        for(int i=0; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int a = s.charAt(i)-'0';
                if(a>max){
                    secMax = max;
                    max = a;
                }
                else if(a<max && a>secMax) secMax = a;
            }
        }
        return secMax;
    }
}