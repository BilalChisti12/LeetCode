class Solution {
    public int subarraySum(int[] nums) {
        int res =0;
        for(int i=0; i<nums.length; i++){
            int l = Math.max(0, i-nums[i]);
            int r = i;
            int sum=0;
            for(int j=l; j<=r; j++){
                sum+=nums[j];
            }
            res+=sum;
        }
        return res;
    }
}