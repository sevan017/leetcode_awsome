package huawei_od._1130;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * 账户流水查询
 * <p>
 * https://blog.csdn.net/qq_45776114/article/details/171434148
 * <p>
 * 知识点：前缀和，二分
 * <p>
 * 小明有一个银行账户，他按时间进行了一系列操作：操作有两种
 * 存入：往账户存入一笔钱。
 * 查询：给定一个金额 x，问从开户到现在，最早在那一次操作之后，账户余额首次达到或超过x; 如果
 * 当前余额始终没有达到x，输出 -1。
 * 注意：账户只有存入，没有取出
 * <p>
 * 输入描述：输入包括一个整数n与一个二维数组 ops:
 * 整数n：表示操作次数 1 <= n <= 10^5
 * 二维数组ops: 格式为 [[1, a], [2, x], ...]， 1表示存入，2 表示查询； [1, a] 表示存入
 * a 元
 *
 */
public class 账户流水查询 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        String input = sc.nextLine().trim();

        String[] tmp = input.isEmpty() ? new String[0] : input.split("\\s+");
        long[][] ops = new long[tmp.length][2];
        for (int i = 0; i < tmp.length; i++) {
            String[] tmp1 = tmp[i].split(",");
            ops[i][0] = Long.parseLong(tmp1[0]);
            ops[i][1] = Long.parseLong(tmp1[1]);
        }
        int[] ans = solve(n, ops);
        for (int i = 0; i < ans.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            System.out.print(ans[i]);
        }
    }

    static int[] solve(int n, long[][] ops) {
        List<Integer> ans = new ArrayList<>();

        // prefix[i]表示第i次存入后的累计余额
        List<Long> prefix = new ArrayList<>();

        // index[i] 表示对应存入操作在ops的下标
        List<Integer> index = new ArrayList<>();

        long balance = 0;
        for (int i = 0; i < n; i++) {
            // 类型
            long type = ops[i][0];
            long value = ops[i][1];

            if (type == 1) {
                // 存入操作
                balance += value;
                prefix.add(balance);
                // 0 - base 转换为 1 - base
                // 数组下标从0 开始，但题目下标理解为1
                index.add(i + 1);
            } else {
                // 查询:
                if (balance < value) {
                    // 查询时余额小于 value
                    ans.add(-1);
                } else {
                    // 查询数组中第一次 超过 value的下标
                    int left = 0, right = prefix.size();
                    while (left < right) {
                        int mid = left + (right - left) / 2;
                        // 找到一个满足条件的，此时继续往最左侧判断
                        if (prefix.get(mid) >= value) {
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    }
                    // while 结束，代表left < right不成立。
                    // 此时left一定等于right，因为每次left都是 + 1。一定不会超过right
                    ans.add(index.get(left));
                }
            }
        }
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        return result;
    }
}






