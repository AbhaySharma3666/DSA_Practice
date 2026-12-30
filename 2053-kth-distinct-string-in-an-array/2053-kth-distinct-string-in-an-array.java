class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freqMap = new LinkedHashMap<>();

        for (int i = 0; i < arr.length; i++) {
            freqMap.put(arr[i], freqMap.getOrDefault(arr[i], 0) + 1);
        }

        int distinct = 0;
        for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == 1) {
                distinct++;
                if (distinct == k) {
                    return entry.getKey();
                }
            }
        }
        return "";
    }
}