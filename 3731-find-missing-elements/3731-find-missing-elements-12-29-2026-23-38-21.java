class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        List<Integer> res = new ArrayList<>();
        int x = nums[0];
        for(int i=1; i<nums.length; i++){
            while(x+1 < nums[i]){
                res.add(++x);
            }
            x=nums[i];
        }
        return res;
    }
}