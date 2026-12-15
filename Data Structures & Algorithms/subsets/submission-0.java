class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        recursion(nums, 0, new ArrayList<>(), list);
        return list;
    }

    void recursion(int[] nums, int s, List<Integer> list, List<List<Integer>> l) {
        if (s == nums.length) {
            l.add(new ArrayList<>(list));
            return;
        }
        int cur = nums[s];
        list.add(cur);
        recursion(nums, s+1, list, l);
        list.remove(list.size() -1);
        recursion(nums, s+1, list, l);
    }
}
