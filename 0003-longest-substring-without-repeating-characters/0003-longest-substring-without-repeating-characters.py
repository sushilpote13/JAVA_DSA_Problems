
class Solution(object):
    def lengthOfLongestSubstring(self, s):

        map = {}
        high, low, maxLen = 0, 0, 0

        while high < len(s):

            ch = s[high]

            if ch in map:
                low = max(low, map[ch] + 1)

            map[ch] = high

            maxLen = max(maxLen, high - low + 1)

            high += 1

        return maxLen
