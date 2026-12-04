class Solution {

    private int[] cache;

    public int climbStairs(int n) {
        cache = new int[n];

        for(int i = 0; i<cache.length;i++){
            cache[i] = -1;
        }

        return dfs(0, n);
    }

    public int dfs(int i, int n){
        if(i >= n) return i == n ? 1 : 0;

        if(cache[i] != -1){
            return cache[i];
        }

        int ans = dfs(i + 1, n) + dfs(i+2, n);

        cache[i] = ans;
        
        return ans;
    }
}
