class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n=nums.length;
        if(n<3){
            return 0;
        }
        int count=0;
        int total=0;
        int[] diff= new int[n];
        for(int i=2;i<n;i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                count++;
                total+=count;
            }else{
                count=0;
            }
        }
        return total;
        
    }
}