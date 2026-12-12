class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        int FirstMax=Integer.MIN_VALUE;
        int SecondMax=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int val=Math.abs(nums[i]);
            if(val>FirstMax){
                SecondMax=FirstMax;
                FirstMax=val;
            }else if(val>SecondMax){
                SecondMax=val;
            }
        }
        return (long)FirstMax*SecondMax*100000L;
    }
}