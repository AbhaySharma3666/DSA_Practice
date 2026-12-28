class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }

        // Frequency map of characters lower and Upper
        int[] need = new int[128];
        for (int i = 0; i < t.length(); i++) {
            need[t.charAt(i)]++;
        }

        int low = 0;
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;
        int missing = t.length();

        for (int high = 0; high < s.length(); high++) {
            char rightChar = s.charAt(high);

            // If this char was still needed, reduce the missing count
            if (need[rightChar] > 0) 
                missing--;
                
            need[rightChar]--;

            // Once all characters from t are covered, try shrinking from the left
            while (missing == 0) {
                int windowLen = high - low + 1;
                if (windowLen < minLen) {
                    minLen = windowLen;
                    minStart = low;
                }

                char leftChar = s.charAt(low);
                need[leftChar]++;
                // If need[leftChar] becomes > 0, we just lost a required character
                if (need[leftChar] > 0) {
                    missing++;
                }
                low++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}