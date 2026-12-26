class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        List<Integer> l = new ArrayList<>();
        for (int i = 0; i < b.size(); i++) {
            if (!l.contains(b.get(i))) {
                l.add(b.get(i));
            } else {
                l.remove(b.get(i));
            }
        }
        Collections.sort(l);
        return l;
    }
}