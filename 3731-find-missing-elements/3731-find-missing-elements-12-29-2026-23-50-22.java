class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Set<Integer> map = new HashSet<>();
        int min = nums[0];
        int max = nums[0];
        for(int i=0; i<nums.length; i++){
            min = Math.min(min, nums[i]);
            max = Math.max(max, nums[i]);
            map.add(nums[i]);
        }
        min++;
        List<Integer> res = new ArrayList<>();
        while(min<max){
            if(!map.contains(min)){
                res.add(min);
            }
            min++;
        }
        return res;
    }
}