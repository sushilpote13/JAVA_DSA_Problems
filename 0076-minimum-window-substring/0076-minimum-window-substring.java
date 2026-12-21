class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        int[] need = new int[128];
        for (char ch : t.toCharArray()) {
            need[ch]++;
        }

        int st = 0;
        int matched = 0;
        int minLen = Integer.MAX_VALUE;
        int startIndex = 0;
        
        for (int en = 0; en < s.length(); en++) {
            char right = s.charAt(en);
            if (need[right] > 0) {
                matched++;
            }
            
            need[right]--;
            
            while (matched == t.length()) {
                if (en - st + 1 < minLen) {
                    minLen = en - st + 1;
                    startIndex = st;
                }
                char left = s.charAt(st);
                need[left]++;
                if (need[left] > 0) {
                    matched--;
                }
                st++;
            }
        }
        
        return minLen == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + minLen);
    }
}