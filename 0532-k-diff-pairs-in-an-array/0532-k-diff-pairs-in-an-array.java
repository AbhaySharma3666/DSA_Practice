class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) return 0;

        Set<Integer> seen = new HashSet<>();
        Set<Integer> starter = new HashSet<>();

        for (int num : nums) {
            // Check if (num - k, num) forms a valid pair
            if (seen.contains(num - k)) {
                starter.add(num - k);
            }
            // Check if (num, num + k) forms a valid pair
            if (seen.contains(num + k)) {
                starter.add(num);
            }
            seen.add(num);
        }
        return starter.size();
    }
}