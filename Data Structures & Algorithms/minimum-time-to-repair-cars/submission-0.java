class Solution {
    public long repairCars(int[] ranks, int cars) {
        // mechanic has ranks[i]
        // ranks * cars* cars minutes
        int[] count = new int[101];
        int minRank = 100, maxRank = 1;
        for(int rank: ranks){
            count[rank]++;
            minRank = Math.min(minRank, rank);
            maxRank = Math.max(maxRank, rank);
        }
        long l = 1;
        // piles of bananas 
        long r = (long) minRank * cars * cars;


        while(l < r){
            long mid = l + (r - l ) / 2;
            long repaired = 0;
            for(int rank: ranks){
                repaired += (long) Math.sqrt(mid / rank);
                if(repaired >= cars){
                    break;
                }
            }
            if(repaired >= cars){
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}
