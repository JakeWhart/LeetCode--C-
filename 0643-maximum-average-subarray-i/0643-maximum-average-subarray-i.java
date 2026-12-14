class Solution {
    public double findMaxAverage(int[] nums, int k) {
      int max = 0;
      int n = nums.length;
      for(int i = 0; i < k ; i++){
        max += nums[i];
      } 
      int sum = max;
      for(int i = k ; i < n;i++){
        sum -= nums[i-k];
        sum += nums[i];
        max = Math.max(sum,max);
      }
     return (double) max / k;
    }
}