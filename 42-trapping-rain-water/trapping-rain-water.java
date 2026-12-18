class Solution {
    public int trap(int[] height) {
        int N = height.length;
        int left = 0, right = N-1, lmax = 0, rmax = 0, totalWater = 0;
        while(left <= right) {
            if(height[left] <= height[right]) {
                if(height[left] >= lmax) lmax = height[left];
                else totalWater += lmax - height[left];
                left++;
            }
            else {
                if(height[right] >= rmax) rmax = height[right];
                else totalWater += rmax - height[right];
                right--;
            }
        }
        return totalWater;
    }
}