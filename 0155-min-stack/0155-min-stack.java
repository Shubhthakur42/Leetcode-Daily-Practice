class MinStack {
    Stack<Long> st;
    Long minVal;
    public MinStack() {
        st=new Stack<>();
        minVal=Long.MAX_VALUE;
    }
    
    public void push(int v) {
        long value=v;
        if(st.isEmpty()){
            st.add(value);
            minVal=value;
        }
        else{
            if(value<minVal) {
                st.add(2*value-minVal);
                minVal=value;
            }
            else st.add(value);
        }
    }
    
    public void pop() {
        if(st.peek()<minVal) minVal=2*minVal-st.peek();
        st.pop();
    }
    
    public int top() {
        if(st.peek()<minVal) {
            // int top=(int) minVal;
            return minVal.intValue();
        }
        else {
            return st.peek().intValue();
            // return top;
        }
    }
    
    public int getMin() {
        return minVal.intValue();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */