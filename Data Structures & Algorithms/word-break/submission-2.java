class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet(wordDict);

        Map<Integer, Boolean> cache = new HashMap<>();

        return dfs(0,s, wordSet, cache);

    }

    public boolean dfs(int i, String s, Set<String> set, Map<Integer, Boolean> cache){
        if(i == s.length()){
            return true;
        }

        if(cache.containsKey(i)){
            return cache.get(i);
        }

        for(int j = i; j<s.length(); j++){
            if(set.contains(s.substring(i, j +1))){
                if(dfs(j + 1, s, set, cache)){
                    cache.put(i, true);
                    return true;
                }
            }
        }
        cache.put(i, false);
        return false;

    }
}
