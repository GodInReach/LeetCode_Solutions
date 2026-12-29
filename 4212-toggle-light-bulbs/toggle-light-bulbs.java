class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> s = new TreeSet<>();
        for(int i : bulbs){
            if(s.contains(i)) s.remove(i);
            else s.add(i);
        }
        return new ArrayList<Integer>(s);
    }
}