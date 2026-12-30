class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        Map<Integer, Boolean> map = new HashMap<>();
        return dfs(0, s, set,map);
    }

    public boolean dfs(int i, String s, Set<String> words, Map<Integer, Boolean> map){
        if(i == s.length()){    
            return true;
        }

        if(map.containsKey(i)){
            return map.get(i);
        }


        for(int j = i; j < s.length(); j++){
            String word = s.substring(i, j+1);

            if(words.contains(word)){
                if(dfs(j + 1, s, words, map)){
                    map.put(i, true);
                    return true;
                }
            }
         
        }

        map.put(i, false);

        return false;



    }
}
