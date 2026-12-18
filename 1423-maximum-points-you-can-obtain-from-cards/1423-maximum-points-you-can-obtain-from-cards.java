
class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int n = cardPoints.length;
        int windowSize = n - k;

        int totalSum = 0;

        for (int point : cardPoints) {
            totalSum += point;
        }

        // All cards are selected
        if (windowSize == 0) {
            return totalSum;
        }

        // Calculate initial window sum
        int windowSum = 0;

        for (int i = 0; i < windowSize; i++) {
            windowSum += cardPoints[i];
        }

        int minSum = windowSum;

        // Sliding window
        for (int i = windowSize; i < n; i++) {

            windowSum += cardPoints[i];
            windowSum -= cardPoints[i - windowSize];

            minSum = Math.min(minSum, windowSum);
        }

        return totalSum - minSum;
    }
}
