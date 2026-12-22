class Solution {
    public int missingElement(int[] nums, int k) {
        int n = nums.length;
        int l = 0, r = n - 1;
        // int target = 0;
        while(l < r){
            int mid = r - (r - l) / 2;
            if(nums[mid] - nums[0] - mid < k){
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return nums[0] + k + l; 
    }
}
