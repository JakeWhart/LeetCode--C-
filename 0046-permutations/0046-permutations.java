class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        int[] visited = new int[nums.length];
        per(nums,temp,ans,visited);
        return ans;
    }
    public static void per(int[] nums, List<Integer> temp, List<List<Integer>> ans,int[] visited){
        if(temp.size() == nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        } 
        for(int i = 0; i < nums.length;i++){
            if(visited[i] == 0){
                temp.add(nums[i]);
                visited[i] = 1;
                per(nums,temp,ans,visited);
                visited[i] = 0;
                temp.remove(temp.size() - 1);
            }
        }
    }
}