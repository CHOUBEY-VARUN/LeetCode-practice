class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int accepted = 0;
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int last = Integer.MIN_VALUE;

        for(int i = 0; i<intervals.length; i++){
            int start = intervals[i][0];
            int end = intervals[i][1];
            if(last > start)continue;

            accepted++;
            last = end;
        }
        return intervals.length - accepted;
    }
}