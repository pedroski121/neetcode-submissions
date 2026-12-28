class Solution {
    public int maxProduct(int[] nums) {
    // Have an outer value 
    // Keep track of the minimum and maximum value while iterating through the array
    // if current value is 0, reset tracked max and min to 1


    /*
        Algorithm:
            initialize a variable to keep track of just the max value 
            another variable to keep track of the min and max value 
                For each num value: 
                    if value == 0:
                        update min and max to zero

                    Get the product of the minimum and maximum 
                        - if value is greater than max - update max value 
                        - if value is less than min - update min value 
                    if updated value is greater than tracked max value - update it 

    */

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
