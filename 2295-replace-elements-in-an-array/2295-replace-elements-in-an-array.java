class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // value -> index mapping
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = map.get(oldVal); // find position

            nums[idx] = newVal;        // replace in array

            map.remove(oldVal);        // remove old value
            map.put(newVal, idx);      // store new value
        }

        return nums;
    }
}