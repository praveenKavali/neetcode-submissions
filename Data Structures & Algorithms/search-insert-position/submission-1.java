class Solution {
    public int searchInsert(int[] nums, int target) {
        // int s = 0, e = nums.length-1;
        // while (s <= e) {
        //     int m = s + (e - s) / 2;
        //     if (nums[m] == target) return m;
        //     if (nums[m] > target) {
        //         e = m - 1;
        //     } else {
        //         s = m + 1;
        //     }
        // }
        // return s;
        return search(nums, 0, nums.length-1, target);
    }

    int search(int[] nums, int s, int e, int target) {
        if (s > e) return s;
        int m = s + (e - s) / 2;
        if (nums[m] == target) return m;
        if (nums[m] > target) {
            return search(nums, s, m-1, target);
        } else {
            return search(nums, m+1, e, target);
        }

    }
}