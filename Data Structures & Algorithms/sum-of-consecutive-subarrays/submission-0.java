class Solution {
    public int getSum(int[] nums) {
        // HashMap<List<Integer>, Integer> map = new HashMap<>();
        // HashSet<Integer[]> seen 
        final int MOD = 1_000_000_007;

        // for loop to insert
        // same-direction sliding window 


        int l = 0;
        int dir = 0;
        long endSum = nums[0];
        long total = nums[0];

        for(int r = 1; r < nums.length; r++){
            int diff = nums[r] - nums[r - 1];

            if(Math.abs(diff) != 1){
                l = r;
                endSum = 0;
                dir = 0;
            } else if (diff != dir){
                l = r - 1;
                endSum = nums[r - 1];
                dir = diff;
            }
            endSum = (endSum + (long) nums[r] * (r - l + 1)) % MOD;
            total = (total + endSum) % MOD;


        }

        // [1], 1
        // [2], 2
        // [3], 3
        // [1, 2], 3
        // [2, 3], 5
        // [1, 2, 3], 6

        // while(l <= r){

        // }


        return (int) total;
    }
}
