class MinStack {
    private Stack<Integer> stack;

    public MinStack() {
        stack = new Stack<>();
        
    }
    
    public void push(int val) {
        stack.push(val);
        
    }
    
    public void pop() {
        if (!stack.isEmpty()) {
            stack.pop();
        }  
    }
    
    public int top() {
        if (!stack.isEmpty()) {
            return stack.peek();
        }
        else return -1;   
    }
    
    public int getMin() {
        Stack<Integer> temp = new Stack<>();
        int min = stack.peek();

        while(!stack.isEmpty()) {
            min = Math.min(min, stack.peek());
            temp.push(stack.pop());
        }

        while(!temp.isEmpty()) {
            stack.push(temp.pop());
        }
        return min;
        
    }
}
