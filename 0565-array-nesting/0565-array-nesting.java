class Solution {
    public int arrayNesting(int[] arr) {
        boolean[] visited = new boolean[arr.length];
        int maxCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (!visited[i]) {
                int current = i;
                int count = 0;
                while (!visited[current]) {
                    visited[current] = true;
                    current = arr[current];
                    count++;
                }
                maxCount = Math.max(maxCount, count);
            }
        }
        return maxCount;
    }
}