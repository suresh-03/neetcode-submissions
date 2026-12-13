/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals.size() == 0){
            return 0;
        }
        Collections.sort(intervals, new Comparator<Interval>() {
            public int compare(Interval a, Interval b) {
                if (a.start != b.start) {
                    return Integer.compare(a.start, b.start);
                }
                return Integer.compare(a.end, b.end);
            }
        });

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        int rooms = 1;

        for (Interval interval : intervals) {
            if (!queue.isEmpty() && interval.start < queue.peek()) {
                rooms++;
            }
            else{
                queue.poll();
            }
            queue.add(interval.end);
        }
        return rooms;
    }
}
/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */
