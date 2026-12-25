class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        Map<Integer,Integer> freq = new HashMap<>();

        int low = 0;
        int maxLen = 0;
        for(int high=0; high<n ; high++){
            freq.put(fruits[high],freq.getOrDefault(fruits[high], 0) + 1);

            while (freq.size() > 2) {
                freq.put(fruits[low], freq.get(fruits[low]) - 1);
                if (freq.get(fruits[low]) == 0) {
                    freq.remove(fruits[low]);
                }
                low++;
            }
            maxLen = Math.max(maxLen, high - low + 1);
        }
        return maxLen;
    }
}