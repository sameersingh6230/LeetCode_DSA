class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] nums = new int[nums1.length + nums2.length];

        int i = 0;
        for (int n : nums1) {
            nums[i++] = n;
        }
        for (int n : nums2) {
            nums[i++] = n;
        }
        int mid = nums.length / 2;
        if (nums.length % 2 == 0) {
            return (nums[mid - 1] + nums[mid]) / 2.0;
        }
        return nums[mid];
    }
}
