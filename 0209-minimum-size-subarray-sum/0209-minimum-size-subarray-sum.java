class Solution {
    public int minSubArrayLen(int target, int[] arr) {
        int low = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int high = 0; high < arr.length; high++) {
            sum += arr[high];

            // Shrink the window from the left
            while (sum >= target) {
                minLen = Math.min(minLen, high - low + 1);
                sum -= arr[low];
                low++;
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}