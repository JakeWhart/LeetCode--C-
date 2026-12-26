class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] dpx = new int[101];
        for(int i = 0; i < bulbs.size();i++){
            if(dpx[bulbs.get(i)] == 0) dpx[bulbs.get(i)] = 1;
            else if(dpx[bulbs.get(i)] == 1) dpx[bulbs.get(i)] = 0;
        }
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 0; i < dpx.length;i++){
            if(dpx[i] == 1) res.add(i);
        } 
        return res;
    }
}