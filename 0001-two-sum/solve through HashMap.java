class Solution {
    public int[] twoSum(int[] nums, int target) {
        int arr[] = new int[2];
        // Map stores: <Number, Its Index>
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int remind = target - nums[i];
            
            if (map.containsKey(remind)) {
                arr[0] = map.get(remind); 
                arr[1] = i;           
                return arr;
            }
            // Store current number and its index for future lookups
            map.put(nums[i], i);
        }
        return arr;
    }
}
