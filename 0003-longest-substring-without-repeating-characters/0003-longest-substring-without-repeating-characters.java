class Solution {
    public int lengthOfLongestSubstring(String s) {        
        int low =0;
        int high=0;
        int len =0;
        while(high < s.length()){
            for(int i = low ; i <  high ; i++){
                if(s.charAt(i) == s.charAt(high)){
                    low = i+1;
                }
            }            
            // increment high
            high++;
            len = Math.max(len,high-low);
        }

        return len;
    }
}