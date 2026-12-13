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
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals,new Comparator<Interval>(){
            public int compare(Interval a, Interval b){
                if(a.end != b.end){
                    return Integer.compare(a.end, b.end);
                }
                return Integer.compare(a.start,b.start);
            }
        });

        int end = -1;

        for(int i = 0; i < intervals.size(); i++){
            Interval interval = intervals.get(i);
            if(interval.start >= end){
                end = interval.end;
            }
            else{
                return false;
            }
        }

        return true;
    }
}
