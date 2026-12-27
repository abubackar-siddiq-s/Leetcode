class Solution {
    public String mergeAlternately(String word1, String word2) {
        int a = word1.length();
        int b = word2.length();
        int n = a + b;
        char[] arr = new char[n];
        int top = 0;
        for (int i = 0; i < Math.max(a, b); i++) {
            if (i < a)
                arr[top++] = word1.charAt(i);
            if (i < b)
                arr[top++] = word2.charAt(i);
        }
        return new String(arr);
    }
}