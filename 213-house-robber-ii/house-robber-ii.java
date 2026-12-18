class Solution {
    public int robbing(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        int[] dp = new int[n];
        dp[0]=nums[0];
        dp[1]=Math.max(dp[0],nums[1]);
        for(int i = 2; i<n; i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+nums[i]);
        }
        return dp[n-1];
    }
    public int rob(int[] nums){
        int n = nums.length;
        if(n==1) return nums[0];
        int[] rob1 = new int[n];
        int[] rob2 = new int[n];
        for(int i = 1; i<n; i++){
            rob1[i-1]=nums[i-1];
            rob2[i]=nums[i];
        }
        return Math.max(robbing(rob1),robbing(rob2));
    }
}