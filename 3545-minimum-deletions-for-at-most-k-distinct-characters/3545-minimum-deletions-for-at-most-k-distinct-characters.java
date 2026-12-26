class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i = 0; i < s.length();i++){
            int fs = s.charAt(i) - 'a';
            freq[fs]++;
        }
        int total_distinct = 0;
        for(int i = 0; i < freq.length;i++){
            if(freq[i] > 0) total_distinct++;
        }
        int res = 0;
        Arrays.sort(freq);
        if(total_distinct == k) return 0;
        for(int i = 0; i < 26 - k;i++){
            res+=freq[i];
        }
        return res;
    }
}