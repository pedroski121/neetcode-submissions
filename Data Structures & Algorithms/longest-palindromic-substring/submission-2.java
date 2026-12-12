class Solution {
    public String longestPalindrome(String s) {
        String maxSubstring = "";
        int maxLen = Integer.MIN_VALUE;


        for(int i = 0; i<s.length(); i++){

            int point1 = i;
            int point2 = i;
   

        while(point1 >= 0 && point2 < s.length() && s.charAt(point1) == s.charAt(point2)){
               if((point2 - point1) >= maxLen){
                maxSubstring = s.substring(point1, point2 + 1);
                maxLen = point2 - point1;
            }

            point1--;
            point2++; 
        }
        point1 = i;
        point2 = i + 1;

         while(point1 >= 0 && point2 < s.length() && s.charAt(point1) == s.charAt(point2)){
               if((point2 - point1) >= maxLen){
                maxSubstring = s.substring(point1, point2 + 1);
                maxLen = point2 - point1;
            }

            point1--;
            point2++; 
        }
        
    }

        return maxSubstring;
        
    }


}
