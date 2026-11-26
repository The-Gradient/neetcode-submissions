class MinStack {
    Stack<Integer> s;
    Stack<Integer> minS;

    public MinStack() {
        s= new Stack<>();
        minS = new Stack<>();
        
    }
    
    public void push(int val) {
        s.push(val);
        /*while(!minS.isEmpty()&&val>minS.peek())
        {
            temp= minS.pop();
            minS.push(val);
            minS.push(temp);

        }*/
        if(minS.isEmpty())
        minS.push(val);
        else if(minS.peek()>=val)
        {
        minS.push(val);
        }

    }
    
    public void pop() {
        int temp = s.pop();
        if(!minS.isEmpty()&&temp==minS.peek())
        {
            minS.pop();
        }
        
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return minS.peek();
    }
}
