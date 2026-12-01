class Solution {
    public int singleNumber(int[] nums) {
        int n=nums.length;
        int ans=0;
        for(int bitInd=0;bitInd<32;bitInd++){
            int cnt=0;
            for(int i=0;i<n;i++){
                if((nums[i]&(1<<bitInd))!=0){
                    cnt++;
                }
            }
            if(cnt%3==1){
                ans=ans|(1<<bitInd);
            }
        }
        return ans;
    }
}