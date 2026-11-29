class MyStack {
    Queue<Integer>q=new ArrayDeque<>();
    int peek;
    public MyStack() {
        peek=0;
    }
    
    public void push(int x) {
        q.add(x);
        peek=x;
    }
    
    public int pop() {
        int x=q.size();
        for(int i=0;i<x-1;i++){
            int y=q.remove();
            q.add(y);
            peek=y;
        }
        return q.remove();
    }
    
    public int top() {
        return peek;
    }
    
    public boolean empty() {
        return q.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */