class MinStack {
    private Deque<Integer> values;
    private Deque<Integer> mins;

    public MinStack() {
        Deque<Integer> a = new ArrayDeque<>();
        Deque<Integer> b = new ArrayDeque<>();

        values = a;
        mins = b;
    }
    
    public void push(int val) {
        if (values.isEmpty() || val < mins.peek()) {
            values.push(val);
            mins.push(val);
        } else {
            values.push(val);
            mins.push(mins.peek());
        }
    }
    
    public void pop() {
        values.pop();
        mins.pop();
    }
    
    public int top() {
        return values.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}
