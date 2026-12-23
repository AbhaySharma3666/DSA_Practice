// In Place 
// T.c = O(n),
// S.c = O(1)

class Solution {
    public int arrayNesting(int[] arr) {
        int maxCount = 0;

        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            int current = i;

            while (arr[current] != -1) {
                int next = arr[current];
                arr[current] = -1; // mark as visited
                current = next;
                count++;
            }

            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}
