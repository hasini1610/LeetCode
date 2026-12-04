class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int n=intervals.length;
        int cnt=0;
        int freetime=-Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(intervals[i][0]>=freetime){
                cnt++;
                freetime=intervals[i][1];
            }
        }
        return (n-cnt);
    }
}