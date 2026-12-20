class Solution {
    public int characterReplacement(String s, int k) {

        int low = 0;
        int maxFreq = 0;
        int maxLen = 0;

        int[] freq = new int[26];

        for (int high = 0; high < s.length(); high++) {

            // Add current character
            char ch = s.charAt(high);
            freq[ch - 'A']++;

            // Update maximum frequency
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // Check if window is invalid
            while ((high - low + 1) - maxFreq > k) {

                freq[s.charAt(low) - 'A']--;
                low++;
            }

            // Update maximum window length
            maxLen = Math.max(maxLen, high - low + 1);
        }

        return maxLen;
    }
}