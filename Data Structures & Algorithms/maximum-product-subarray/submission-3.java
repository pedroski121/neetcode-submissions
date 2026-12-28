class Solution {
    public int maxProduct(int[] nums) {
    
    int max = Integer.MIN_VALUE;
    int[] min_max = new int[2];
    min_max[0] = 1;
    min_max[1] = 1;

    for(int i = 0; i < nums.length; i++){
        
        int num = nums[i];
        
        int curr_max = Math.max(num, Math.max(min_max[0] * num, min_max[1] * num));
        int curr_min = Math.min(num, Math.min(min_max[0] * num, min_max[1] * num));

        min_max[1] = curr_max;
        min_max[0] = curr_min;

        max = Math.max(max, min_max[1]);
    }
    return max;
}
}
