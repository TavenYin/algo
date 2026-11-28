package leetcode.p155_MinStack;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class MinStack {
    record Element (int value, int currentMin) {}
    List<Element> list = new ArrayList<>(3 * 10000);
    int min = Integer.MAX_VALUE;

    public MinStack() {
        
    }
    
    public void push(int value) {
        if (value < min) {
            min = value;
        }
        list.add(new Element(value, min));
    }
    
    public void pop() {
        list.removeLast();
        min = list.isEmpty() ? Integer.MAX_VALUE : list.getLast().currentMin;
    }
    
    public int top() {
        return list.getLast().value;
    }
    
    public int getMin() {
        return min;
    }

    public static void main(String[] args) {
        // 1. 把 LeetCode 复制过来的两行分别贴到 opsLine / argsLine
        // 2. 或在仓库根目录: java leetcode.p155_MinStack.MinStack '<ops行>' '<args行>'
        String opsLine = "[\"MinStack\",\"push\",\"push\",\"push\",\"getMin\",\"pop\",\"top\",\"getMin\"]";
        String argsLine = "[[],[-2],[0],[-3],[],[],[],[]]";
        if (args.length >= 2) {
            opsLine = args[0];
            argsLine = args[1];
        }

        List<String> ops = parseStringArray(opsLine);
        List<int[]> callArgs = parseNestedArgs(argsLine);

        MinStack stack = null;
        List<String> output = new ArrayList<>();
        for (int i = 0; i < ops.size(); i++) {
            String op = ops.get(i);
            int[] params = callArgs.get(i);
            switch (op) {
                case "MinStack" -> {
                    stack = new MinStack();
                    output.add("null");
                }
                case "push" -> {
                    stack.push(params[0]);
                    output.add("null");
                }
                case "pop" -> {
                    stack.pop();
                    output.add("null");
                }
                case "top" -> output.add(String.valueOf(stack.top()));
                case "getMin" -> output.add(String.valueOf(stack.getMin()));
                default -> throw new IllegalArgumentException("未知操作: " + op);
            }
        }
        System.out.println(output.stream().collect(Collectors.joining(",", "[", "]")));
    }

    private static List<String> parseStringArray(String line) {
        String inner = line.trim();
        if (inner.startsWith("[")) {
            inner = inner.substring(1, inner.length() - 1);
        }
        List<String> result = new ArrayList<>();
        for (String part : inner.split(",")) {
            result.add(part.trim().replaceAll("^\"|\"$", ""));
        }
        return result;
    }

    /** 解析 LeetCode 形如 [[],[-2],[0],[-3],[],[],[],[]] 的参数行 */
    private static List<int[]> parseNestedArgs(String line) {
        String inner = line.trim().substring(1, line.trim().length() - 1);
        String[] parts = inner.split("\\],\\[");
        List<int[]> result = new ArrayList<>();
        for (String part : parts) {
            part = part.replace("[", "").replace("]", "").trim();
            if (part.isEmpty()) {
                result.add(new int[0]);
            } else {
                result.add(new int[]{Integer.parseInt(part)});
            }
        }
        return result;
    }
}
