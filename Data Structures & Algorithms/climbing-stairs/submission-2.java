class Solution {
    public int climbStairs(int n) {


        int[] ways = new int[n + 1];

        ways[n] = 1;
        ways[n - 1] = 1;

        int i = n -2;

       while( i>= 0){
            ways[i] = ways[i+1] + ways[i+2];
            i--;
       }

       return ways[0];
    }
}
