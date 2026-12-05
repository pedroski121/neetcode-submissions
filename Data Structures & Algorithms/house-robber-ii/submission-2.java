class Solution {
    public int rob(int[] nums) {
        
        if(nums.length == 1) return nums[0];

        int[] cacheRob1 = new int[nums.length];

        int[] cacheRob2 = new int[nums.length];

        for(int i = 0; i<nums.length;i++){
            cacheRob1[i] = -1;
            cacheRob2[i] = -1;
        }

        return Math.max(dfs(0, cacheRob1, Arrays.copyOfRange(nums, 0, nums.length - 1)), 
        dfs(0, cacheRob2, Arrays.copyOfRange(nums, 1, nums.length)));
         
    }

    public int dfs(int i, int[] cache, int[] nums){
        if(i >= nums.length){
            return 0;
        }

        if(cache[i] != -1){
            return cache[i];
        }

        int ans = Math.max(dfs(i + 1, cache, nums), nums[i] + dfs(i+2, cache, nums));
        cache[i] = ans;
        return ans;
    }
}
