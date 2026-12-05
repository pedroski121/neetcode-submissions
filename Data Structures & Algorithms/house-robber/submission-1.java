class Solution {
    private int[] cache;
    public int rob(int[] nums) {
        cache = new int[nums.length];

        for(int i = 0; i<cache.length; i++){
            cache[i] = -1;
        }

        return dfs(nums, 0);
    }

    public int dfs(int[] nums, int i) {
        if(i>=nums.length){
            return 0;
        }

        if(cache[i] != -1){
            return cache[i];
        }

        int maximum = Math.max(nums[i] + dfs(nums, i + 2), dfs(nums, i + 1));

        cache[i] = maximum;
        return maximum;
    }
}
