class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s=new Stack<>();
        int X;
        int Y;
        for(String op : tokens)
        {
            switch(op)
            {
                case "+" :  X=s.pop();
                            Y=s.pop();
                           s.push(Y+X);
                           break;
                case "-" :  X=s.pop();
                            Y=s.pop();
                           s.push(Y-X);
                           break;
                 case "*" : X=s.pop();
                            Y=s.pop();
                           s.push(Y*X);
                           break;
                 case "/" : X=s.pop();
                            Y=s.pop();
                           s.push(Y/X);
                           break;
                default : s.push(Integer.parseInt(op));
            }
        }
        return s.pop();
        
    }
}
