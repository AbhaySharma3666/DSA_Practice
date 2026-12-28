class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: difference array for existing bulbs
        for (int i = 0; i < n; i++) {
            int radius = lights[i];
            if (radius > 0) {
                int left = Math.max(0, i - radius);
                int right = Math.min(n - 1, i + radius);

                diff[left] += 1;
                if (right + 1 < n) {
                    diff[right + 1] -= 1;
                }
            }
        }

        // Step 2: Compute prefix sum
        int[] lit = new int[n];
        int current = 0;
        for (int i = 0; i < n; i++) {
            current += diff[i];
            lit[i] = current;
        }

        // Step 3: place new bulbs (radius 1 covers 3 positions)
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (lit[i] > 0)
                i++; // Already illuminated
            else {
                // Dark cell: place a bulb at i + 1 to cover [i, i + 1, i + 2]
                addedBulbs++;
                i += 3;
            }
        }
        return addedBulbs;
    }
}
