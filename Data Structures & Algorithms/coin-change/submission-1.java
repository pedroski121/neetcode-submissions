class Solution {
    public int coinChange(int[] coins, int amount) {
        Map<Integer, Integer> memo = new HashMap<>();
        int ans = dfs(coins, amount, memo);
        return  ans >= Integer.MAX_VALUE ? -1 : ans;
    }

    public int dfs(int[] coins, int amount, Map<Integer, Integer> memo){
        if(amount == 0){
            return 0;
        }

        int res = Integer.MAX_VALUE;

           if(memo.containsKey(amount)){
            return memo.get(amount);
        }

    for(int i = 0; i < coins.length; i++){

     

        if(amount - coins[i] >= 0){
            int x =  dfs(coins, amount - coins[i], memo);
            if(x != Integer.MAX_VALUE){
                res = Math.min(res, x+1);
            }
        }

        memo.put(amount, res);
    }
    return res;
   }
}
