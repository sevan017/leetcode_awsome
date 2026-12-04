package daily_question._2026._1204;

import java.util.Arrays;

// https://leetcode.cn/problems/minimum-value-to-get-positive-step-by-step-sum/?envType=problem-list-v2&envId=prefix-sum
public class minimum_value_to_get_positive_step_by_step_sum {

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minStartValue1(new int[]{-3, 2, -3, 4, 2}));
        System.out.println(s.minStartValue2(new int[]{-3, 2, -3, 4, 2}));
    }

    static class Solution {

        // 前缀和解答
        public int minStartValue1(int[] nums) {
            // 将数组中的负数
            int minVal = Integer.MAX_VALUE, sum = 0;
            for (int num : nums) {
                sum += num;
                minVal = Math.min(sum, minVal);
            }
            return minVal > 0 ? 1 : 1 - minVal;
        }

        // 二分查找的方式
        public int minStartValue2(int[] nums) {
            // 找出最小值
            int m = Arrays.stream(nums).min().getAsInt();
            if (m >= 0) {
                return 1;
            }
            // -m * nums.length + 1 表示数组中全部都是最小值-m， right也能满足
            int left = 1, right = -m * nums.length + 1;
            // left <= right 当left == right是答案时会出现死循环。
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (valid(mid, nums)) {
                    // mid满足条件, right继续缩小试探（可能存在更小的数字满足，但也有可能不存在，所以mid值需要保留）
                    right = mid;
                } else {
                    // mid 不满足条件，mid小了
                    left = mid + 1;
                }
            }
            return right;
        }

        boolean valid(int mid, int[] nums) {
            int sum = mid;
            for (int num : nums) {
                sum += num;
                // 说明 mid不能保证所有数字大于等于1
                if (sum < 1) {
                    return false;
                }
            }
            return true;
        }
    }
}
