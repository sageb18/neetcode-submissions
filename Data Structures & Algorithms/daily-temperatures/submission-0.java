class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[temperatures.length];
        int poppedIndex = 0;

        // iterate through temperatures
        // check if stack is not empty, check if curr value greater than temperatures[stack.peek()]
        // if curr value greater, pop. keep track of popped index
        // the difference between i and pop is how long the day of poppedIndex waited for a hotter temp
        // repeat this until curr value is not greater, then push

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                poppedIndex = stack.pop();
                result[poppedIndex] = i - poppedIndex;
            }

            stack.push(i);
        }

        return result;
    }
}
