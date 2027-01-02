class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
         gen(ans,n,"",0,0);
         return ans;
    }
    public static void gen(List<String> ans, int n, String temp, int open, int close){
        if(n*2 == temp.length()){
            ans.add(temp);
            return ;
        }
        if(open < n){
            gen(ans,n,temp+"(",open+1,close);
            
        }
        if(close < open){
            gen(ans,n,temp+")",open,close+1);
            
        }
    }
}