class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int low = 0;
        int high = n - 1;
        while (low < high) {
            int mid = low + (high - low+1) / 2; 
            if (nums[mid] > nums[mid - 1]) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return high;
    }
}