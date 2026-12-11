
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;

        int left = 1;
        int right = n;

        while (left < right) {
            int sum = numbers[left - 1] + numbers[right - 1];

            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{};
    }
}
