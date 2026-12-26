class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[] = new boolean[100];

        for(int val : bulbs){
            arr[val-1] =! arr[val-1] ;
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            if (arr[i]) {
                result.add(i + 1); 
            }
        }
        return result;
    }
}