
class Solution {
    public int lengthOfLIS(int[] nums) {

        int n = nums.length;

        int[] tails = new int[n];
        int len = 0;

        for (int x : nums) {

            int low = 0;
            int high = len;

            while (low < high) {

                int mid = low + (high - low) / 2;

                if (tails[mid] < x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }

            tails[low] = x;

            if (low == len) {
                len++;
            }
        }

        return len;
    }
}
