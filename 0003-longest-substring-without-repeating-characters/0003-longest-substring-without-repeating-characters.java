class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int l=0,r=0,maxi=0;
        int hash[]=new int[256];
        Arrays.fill(hash,-1);
        while(r<n){
            if(hash[s.charAt(r)]!=-1){
                if(hash[s.charAt(r)]>=l){
                    l=hash[s.charAt(r)]+1;
                }
            }
            maxi=Math.max(maxi,r-l+1);
            hash[s.charAt(r)]=r;
            r++;
        }
        return maxi;
    }
}