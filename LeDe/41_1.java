class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (n > 0) seen.add(n);
        }
        int i = 1;
        while (seen.contains(i)) i++;
        return i;
    }
}
