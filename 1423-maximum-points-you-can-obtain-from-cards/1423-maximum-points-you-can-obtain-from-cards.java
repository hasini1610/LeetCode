class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int ls=0,rs=0,maxi=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            ls+=cardPoints[i];
        }
        maxi=Math.max(maxi,ls);
        int rightInd=n-1;
        for(int i=k-1;i>=0;i--){
            ls-=cardPoints[i];
            rs+=cardPoints[rightInd];
            maxi=Math.max(maxi,ls+rs);
            rightInd-=1;
        }
        return maxi;
    }
}