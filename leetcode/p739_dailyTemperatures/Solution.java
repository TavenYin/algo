package leetcode.p739_dailyTemperatures;

import java.util.LinkedList;

public class Solution {
    public record Element(int index, int value) {}

    public int[] dailyTemperatures(int[] temperatures) {
        var monotonicStack = new LinkedList<Element>();
        var result = new int[temperatures.length];
        for (int index = 0; index < temperatures.length; index++) {
            var temperature = temperatures[index];
            // pop 所有元素
            while (!monotonicStack.isEmpty() && monotonicStack.getLast().value < temperature) {
                var e = monotonicStack.removeLast();
                result[e.index] = index - e.index;
            }
            monotonicStack.add(new Element(index, temperature));
        }
        return result;
    }

    public static void main(String[] args) {
        var input = new int[] {73,74,75,71,69,72,76,73};
        new Solution().dailyTemperatures(input);
    }
}
