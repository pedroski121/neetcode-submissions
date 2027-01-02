class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] cache = new int[nums.length][nums.length + 1];

        for(int[] c: cache){
            Arrays.fill(c, -1);
        }

        return dfs(0, nums, -1, cache);
    }

    public int dfs(int currIndex, int[] nums, int prevIndex, int[][] cache){
        if(currIndex == nums.length){
            return 0;
        }

        if(cache[currIndex][prevIndex+1] != -1){
            return cache[currIndex][prevIndex + 1];
        }


        int lcs = dfs(currIndex + 1, nums, prevIndex, cache);
        

        if(prevIndex == -1 || nums[currIndex] > nums[prevIndex]){
            lcs = Math.max(lcs, 1 + dfs(currIndex + 1, nums, currIndex, cache));
        }

        cache[currIndex][prevIndex+1] = lcs;

        return lcs;
    }
}
