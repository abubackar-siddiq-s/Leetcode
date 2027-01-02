class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for (int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > max){
                    smax = max;
                    max = num;
                } else if(num < max && num > smax){
                    smax = num;
                }
            }
        }
        return smax == Integer.MIN_VALUE ? -1 : smax;
    }
}