package leetcode.p435_eraseOverlapIntervals;

import java.util.Arrays;

public class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        // 顺序排序
        Arrays.sort(intervals, (i1, i2) -> Integer.compare(i1[0], i2[0]));
        var removeCount = 0;
        var current = intervals[0];
        var index = 1;
        while (index < intervals.length) { 
            var next = intervals[index];
            if (current[1] <= next[0]) { 
                current = next;
                index++;
                continue;
            }

            // 相交的情况, 保留 x[1] 更小的值
            if (current[1] > next[1]) {
                // 前值更大
                current = next;
                index++;
                removeCount++;
            } else {
                index++;
                removeCount++;
            }
        }

        return removeCount;
    }

    public static void main(String[] args) {
        // 1. 直接把 LeetCode 的输入贴在双引号里
        String input = "[[1,2],[1,2],[1,2]]";
        
        // 2. 核心转换逻辑：利用正则和 Stream 流一气呵成
        int[][] intervals = Arrays.stream(input.substring(2, input.length() - 2).split("\\],\\["))
                .map(row -> Arrays.stream(row.split(",")).mapToInt(Integer::parseInt).toArray())
                .toArray(int[][]::new);
        System.out.println(new Solution().eraseOverlapIntervals(intervals));
    }
}
