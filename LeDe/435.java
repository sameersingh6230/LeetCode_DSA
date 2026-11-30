class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        if (n == 0) return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int[] dp = new int[n];
        dp[0] = 1;
        int lastEnd = intervals[0][1];
        int best = 1;
        for(int i = 1; i < n; i++){
            if(intervals[i][0] >= lastEnd){
                dp[i] = best + 1;
                lastEnd = intervals[i][1];
            } else {
                dp[i] = best;
            }
            best = Math.max(best, dp[i]);
        }
        return n - best;
    }
}
