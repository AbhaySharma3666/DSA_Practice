class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0 ) return 0;
        HashSet<Character> set = new HashSet<>();
        int low = 0;
        int maxLen = 0;
        for (int high=0 ; high<s.length() ; high++){
            char current = s.charAt(high);
            while (set.contains(current)) {
                set.remove(s.charAt(low));
                low++;
            }
            set.add(current);
            maxLen = Math.max(maxLen, high - low + 1);
        } 
        return maxLen;
    }
}
