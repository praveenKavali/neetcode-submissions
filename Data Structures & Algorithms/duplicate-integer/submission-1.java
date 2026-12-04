class Solution {
    //Idea is to store all the number in set, check before storing whether it is alredy presented, if so then return true, after after loops runs return false
    public boolean hasDuplicate(int[] nums) {
        // Set<Integer> set = new HashSet<>();
        // for (int num : nums) {
        //     if (set.contains(num)) {
        //         return true;
        //     }
        //     set.add(num);
        // }
        // return false;
        Arrays.sort(nums);
        for (int i=1; i<nums.length; i++) {
            if (nums[i] == nums[i-1]) return true;
        }
        return false;
    }
}