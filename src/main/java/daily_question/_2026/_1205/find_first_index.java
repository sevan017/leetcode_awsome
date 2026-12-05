package daily_question._2026._1205;

// https://leetcode.cn/problems/find-the-index-of-the-first-occurrence-in-a-string/submissions/
public class find_first_index {
    public static void main(String[] args) {
        System.out.println(Solution.strStr("mississippi", "issip"));
    }

    static class Solution {
        static public int strStr(String ss, String pp) {
            if (ss.length() < pp.length()) {
                return -1;
            }
            // kmp 算法
            // ss: 原串 pp: 匹配串
            int n = ss.length(), m = pp.length();
            // 原串和匹配串前面都加空格，使其下标从1开始
            ss = " " + ss;
            pp = " " + pp;

            char[] s = ss.toCharArray();
            char[] p = pp.toCharArray();

            // 构建next 数组，数组长度为匹配串的长度
            int[] next = new int[m + 1];
            // 构建过程 i = 2, j = 0 开始，i 小于等于匹配串长度
            for (int i = 2, j = 0; i <= m; i++) {
                // 匹配不成功的话， j = next(j)
                while (j > 0 && p[i] != p[j + 1]) j = next[j];
                // 匹配成功的话 j++
                if (p[i] == p[j + 1]) j++;
                // 更新next[i], 结束本次循环
                next[i] = j;
            }

            // 匹配过程， i= 1, j = 0开始i 小于等于原串长度
            for (int i = 1, j = 0; i <= n; i++) {
                // 匹配不成功 j = next[j]
                while (j > 0 && s[i] != p[j + 1]) j = next[j];
                // 匹配成功 j++, 结束本次循环后i++
                if (s[i] == p[j + 1]) j++;
                // 整段匹配成功，返回下标
                if (j == m) return i - m;
            }
            return -1;
        }
    }
}
