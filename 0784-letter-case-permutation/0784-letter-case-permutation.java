class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        perm(ans,s,0,"");
        return ans;
    }
    public static void perm(List<String> ans,String s, int idx, String temp){
        if(temp.length() == s.length()){
            ans.add(temp);
            return;
        }
        char ch = s.charAt(idx);
        if(Character.isDigit(ch)){
            perm(ans,s,idx+1,temp+ch);
        }
        else{
            perm(ans,s,idx+1,temp+Character.toLowerCase(ch));
            perm(ans,s,idx+1,temp+Character.toUpperCase(ch));
        }

    }
}