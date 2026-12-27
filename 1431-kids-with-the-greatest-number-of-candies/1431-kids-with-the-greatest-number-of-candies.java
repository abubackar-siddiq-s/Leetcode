class Solution {
    public List<Boolean> kidsWithCandies(int[] c, int ext) {
        List<Boolean> l = new ArrayList<>();
        int max = 0;
        for (int i = 0; i < c.length; i++) {
            max = Math.max(max, c[i]);
        }
        for (int i = 0; i < c.length; i++) {
            if (c[i] + ext >= max) {
                l.add(true);
            } else {
                l.add(false);
            }
        }
        return l;
    }
}