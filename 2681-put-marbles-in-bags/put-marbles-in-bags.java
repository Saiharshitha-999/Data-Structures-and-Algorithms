import java.util.Arrays;

class Solution {
    public long putMarbles(int[] weights, int k) {
        int n = weights.length;
        
        if (k == 1 || k == n) {
            return 0;
        }
        
        long[] pairSums = new long[n - 1];
        for (int i = 0; i < n - 1; i++) {
            pairSums[i] = (long) weights[i] + weights[i + 1];
        }
        
        Arrays.sort(pairSums);
        
        long minScore = 0;
        long maxScore = 0;
        
        for (int i = 0; i < k - 1; i++) {
            minScore += pairSums[i];
            maxScore += pairSums[n - 2 - i];
        }
        
        return maxScore - minScore;
    }
}
