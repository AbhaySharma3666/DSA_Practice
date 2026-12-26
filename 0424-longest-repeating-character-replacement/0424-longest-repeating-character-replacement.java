class Solution {
    public int characterReplacement(String s, int k) {
        
        int [] arr = new int[26];
        int low=0;
        int maxFreq=0;
        int maxLen = 0;

        for ( int high=0 ; high<s.length() ; high++){
            int idx = s.charAt(high) - 'A';
            arr[idx] += 1;

            maxFreq = Math.max(maxFreq, arr[idx]);

            // If characters to replace > k, shrink the window from the left
            while ((high - low + 1) - maxFreq > k) {
                arr[s.charAt(low) - 'A'] -= 1;
                low++;
            }

            // Update the maximum valid window length
            maxLen = Math.max(maxLen, high - low + 1);
        }
        return maxLen;
    }
}