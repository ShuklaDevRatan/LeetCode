class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store value -> index mapping
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform all operations
        for (int i = 0; i < operations.length; i++) {

            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            int index = map.get(oldValue);

            map.remove(oldValue);
            map.put(newValue, index);

            nums[index] = newValue;
        }

        return nums;
    }
}