class Solution {
    public int countSubstrings(String s) {
        int numberOfSubstrings = 0;

        for(int i = 0; i<s.length(); i++){
            // if substring is odd
            int start = i;
            int end = i;

            while(start >= 0 && end < s.length() && s.charAt(start) == s.charAt(end)){
                numberOfSubstrings++;
                start--;
                end++;
            }   

            // substring is even
            start = i;
            end = i+ 1;

             while(start >= 0 && end < s.length() && s.charAt(start) == s.charAt(end)){
                numberOfSubstrings++;
                start--;
                end++;
            }   

        }

        return numberOfSubstrings;

    }
}
