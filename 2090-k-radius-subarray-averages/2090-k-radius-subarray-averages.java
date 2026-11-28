class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n=nums.length;
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        int ws=2*k+1;

        if(ws>n){
            return ans;
        }

        long sum=0;
        for(int i=0;i<ws;i++){
            sum+=nums[i];
        }

        ans[k]=(int)(sum/ws);

        for(int i=ws;i<n;i++){
            sum+=nums[i];
            sum-=nums[i-ws];

            int center=i-k;
            ans[center]=(int)(sum/ws);
        }
        return ans;
    }
}