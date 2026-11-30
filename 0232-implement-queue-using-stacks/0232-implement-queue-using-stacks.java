class MyQueue {
    Stack<Integer> st=new Stack<>();
    int peek;
    public MyQueue() {
        peek=0;
    }
    
    public void push(int x) {
        if(st.size()==0) peek=x;
        st.push(x);
        
    }
    
    public int pop() {
        int size=st.size();
        if(size==1) return st.pop();
        
        Stack<Integer> st1=new Stack<>();
        while(st.size()!=1){
            st1.push(st.pop());
        }
        int ans=st.pop();
        peek=st1.peek();

         while(st1.size()!=0){
            st.push(st1.pop());
        }
        return ans;
    }
    
    public int peek() {
        return peek;
    }
    
    public boolean empty() {
        return st.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */