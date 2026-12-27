class Solution {
    public String mergeAlternately(String w1, String w2) {
        int n = w1.length() + w2.length();
        int top = 0;
        char[] arr = new char[n];
        for (int i = 0; i < Math.max(w1.length(), w2.length()); i++) {
            if(i < w1.length()) arr[top++] = w1.charAt(i);
            if(i < w2.length()) arr[top++] = w2.charAt(i);
        }
        return new String(arr);
    }
}