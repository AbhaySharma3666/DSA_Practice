class Solution {
    public int flipLights(int n, int presses) {
        if(presses == 0) return 1;
        // 1 bulb
        if(n == 1) return 2;

        // 2 bulb
        if(n == 2 ){
            if(presses == 1) return 3;
            return 4;
        }
        // presses 1 at a time
        if (presses == 1) return 4;
        if (presses == 2) return 7;
        return 8;
    }
}