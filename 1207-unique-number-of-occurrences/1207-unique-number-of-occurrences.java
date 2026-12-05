class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer , Integer> freqMap = new HashMap<>();
        // 1. Count occurrences of each number
        for (int num : arr){
            freqMap.put(num, freqMap.getOrDefault(num,0)+1);
        }
        // 2. Compare unique frequencies count with unique elements count
        Set<Integer> uniqueCount = new HashSet<>(freqMap.values());
        uniqueCount.size();
        return freqMap.size() == uniqueCount.size();
    }
}

/*
Time Complexity: $O(n)
Space Complexity: $O(n)
 */