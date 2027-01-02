
class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int sum = 0;
        int minlength = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right];

            // Shrink the window continuously until sum becomes less than target.(while)
            // if condition will find only for one window so we using while loop to find it for all the window


            while (sum >= target) {

                int length = right - left + 1;

                if (length < minlength) {
                    minlength = length;
                }

                sum -= nums[left];
                left++;
            }
        }

        if (minlength == Integer.MAX_VALUE) {
            return 0;
        }

        return minlength;
    }
}
