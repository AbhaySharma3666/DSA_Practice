class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        Map<String, Integer> freqMap = new HashMap<>();
        int[] charCount = new int[26];
        int unique = 0;
        int maxOccur = 0;
        int left = 0;

        for(int right=0 ; right<s.length() ; right++){
            //Add right char to window
            int rIdx = s.charAt(right) - 'a';
            if(charCount[rIdx] == 0){
                unique++;
            }
            charCount[rIdx]++;

            // shrink windo if it exceeds minSize
            if (right - left + 1 > minSize) {
                int lIdx = s.charAt(left) - 'a';
                charCount[lIdx]--;
                if (charCount[lIdx] == 0) {
                    unique--;
                }
                left++;
            }

            // Evaluate valid window of exact length minSize
            if (right - left + 1 == minSize && unique <= maxLetters) {
                String sub = s.substring(left, right + 1);
                int count = freqMap.getOrDefault(sub, 0) + 1;
                freqMap.put(sub, count);
                maxOccur = Math.max(maxOccur, count);
            }
        }

        return maxOccur;
    }
}