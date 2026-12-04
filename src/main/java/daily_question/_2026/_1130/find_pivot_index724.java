package daily_question._2026._1130;

public class find_pivot_index724 {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.pivotIndex(new int[]{-1, -1, 0, 1, 1, 0}));
        System.out.println(s.pivotIndex2(new int[]{-1, -1, 0, 1, 1, 0}));
    }

    static class Solution {
        public int pivotIndex(int[] nums) {
            int n = nums.length;
            int[] rsum = new int[n + 2];
            rsum[n + 1] = 0;
            // 从右侧计算一个前缀和
            for (int i = n - 1; i >= 0; i--) {
                rsum[i + 1] = nums[i] + rsum[i + 2];
            }
            rsum[0] = rsum[1];

            int[] lsum = new int[n + 2];
            lsum[0] = 0;
            // 从右侧计算一个前缀和
            for (int i = 0; i < n; i++) {
                lsum[i + 1] = nums[i] + lsum[i];
            }
            lsum[n + 1] = lsum[n - 1];

            // rsum, lsum最小长度为 3(n = 1)
            for (int i = 1; i <= n; i++) {
                if (lsum[i - 1] == rsum[i + 1]) {
                    return i - 1;
                }
            }
            return -1;
        }

        // 使用两个变量代替 数组
        public int pivotIndex2(int[] nums) {
            int sumLeft = 0, sumRight = 0, n = nums.length;
            for (int num : nums) {
                sumRight += num;
            }
            for (int i = 0; i < n; i++) {
                if (sumLeft == sumRight - nums[i]) {
                    return i;
                }
                sumLeft += nums[i];
                sumRight -= nums[i];
            }
            return -1;
        }

    }
}
