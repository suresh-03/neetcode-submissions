class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;

     Arrays.sort(intervals, new Comparator<int[]>() {
    @Override
    public int compare(int[] a, int[] b) {
        if (a[1] != b[1]) {
            return Integer.compare(a[1], b[1]); // descending by end (a[1])
        }
        return Integer.compare(a[0], b[0]); // descending by start (a[0]) on tie
    }
});


        int count = 1;

        int e = intervals[0][1];

        for(int i = 1; i < n; i++){
            if(intervals[i][0] >= e){
                count++;
                e = intervals[i][1];
            }
        }

        return n-count;
    }
}
