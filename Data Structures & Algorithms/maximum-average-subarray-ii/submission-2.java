class Solution {
    public double findMaxAverage(int[] nums, int k) {
        // The answer must lie between the smallest and largest element
        double lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
        for (int x : nums) {
            lo = Math.min(lo, x);
            hi = Math.max(hi, x);
        }

        // Binary search on the average until the range is tight enough
        while (hi - lo > 1e-5) {
            double mid = (lo + hi) / 2;
            if (canReach(nums, k, mid)) {
                lo = mid;   // some subarray averages >= mid, so go higher
            } else {
                hi = mid;   // no subarray reaches mid, so go lower
            }
        }
        return lo;
    }

    // Is there a subarray of length >= k whose average is >= target?
    private boolean canReach(int[] nums, int k, double target) {
        double sum = 0;      // prefix sum of (nums[j] - target) up to i
        double prev = 0;     // prefix sum ending k elements behind i
        double minPrev = 0;  // smallest of those earlier prefix sums

        // First window of length k
        for (int i = 0; i < k; i++) {
            sum += nums[i] - target;
        }
        if (sum >= 0) return true;

        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - target;
            prev += nums[i - k] - target;
            minPrev = Math.min(minPrev, prev);
            // Subtracting the smallest earlier prefix gives the best
            // subarray ending at i with length >= k
            if (sum - minPrev >= 0) return true;
        }
        return false;
    }
}
