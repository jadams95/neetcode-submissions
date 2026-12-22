class Solution {
    public int mySqrt(int x) {
        // a power divided by itself 
        long r = x;
        while( r * r > x){
            r = (r + x / r ) >> 1;
        }



        return (int) r;
    }
}