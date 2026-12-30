class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Map<Integer, Boolean> map = new HashMap<>();
        return dfs(s, 0, wordDict, map);

    }

    public boolean dfs(String s, int i, List<String> words, Map<Integer, Boolean> map){

        if(i == s.length()){
            return true;
        }

        if(map.containsKey(i)){
            return map.get(i);
        }


        for(String word: words){
            if(i + word.length() <= s.length()){
             String currWord = s.substring(i, i + word.length());
            if(currWord.equals(word)){
                if(dfs(s, i+word.length(), words, map)){
                    map.put(i, true);
                    return true;
                }
            }
            }
          
        }

        map.put(i, false);

        return false;
    }
}
