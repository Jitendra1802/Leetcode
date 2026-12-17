class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int prevSubLen=0;
        int i=0;
        int res=1;

        while(i<n){
            int j=i;
            while(j+1<n && nums[j]<=nums[j+1]){
                j++;
            }
            int len=j-i+1;
            //case 1: Increase 1
            res=Math.max(res, Math.min(len+1,n));
            // Case 2: Explore merging
            if(i>=2){
                boolean changeLeft=(nums[i-2]<=nums[i]);
                boolean changeCurr=(i+1)<n && (nums[i-1]<=nums[i+1]);

                if(changeLeft || changeCurr){
                    res= Math.max(res, prevSubLen+len);
                }
            }
            prevSubLen=len;
            i=j+1;
        }
        return res;
    }
}