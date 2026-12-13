class Solution {

    public int numDecodings(String s) {
        Map<Integer, Integer> dp = new HashMap<>();
        return dfs(0, s, dp);
    }


    public int dfs(int i, String s, Map<Integer, Integer> mp){
        if(i == s.length()) return 1;

        if(s.charAt(i) == '0') return 0;

        if(mp.containsKey(i)){
            return mp.get(i);
        }

        int res = dfs(i+1, s, mp);

        

        if(i < s.length() - 1){
            if(s.charAt(i) == '1' || (s.charAt(i) == '2' && s.charAt(i+1) < '7') ){
                res += dfs(i+2, s, mp);
            }
        }

        mp.put(i, res);

        return res;
    }
}
