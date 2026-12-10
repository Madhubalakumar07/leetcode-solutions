class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i=0; i<operations.length; i++){
            int tar = operations[i][0], rep = operations[i][1];
            int ind = map.get(tar);
            nums[ind] = rep;
            map.remove(tar);
            map.put(rep, ind);
        }
        return nums;
    }
}