class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<tokens.length;i++)
        {
            if(tokens[i].equals("+"))
            {
                int a = stack.pop();
                int b = stack.pop();
                int ans = a+b;
                stack.push(ans);
            }
            else if(tokens[i].equals("-"))
            {
                int a = stack.pop();
                int b = stack.pop();
                int ans = b-a;
                stack.push(ans);
            }
            else if(tokens[i].equals("*"))
            {
                int a = stack.pop();
                int b = stack.pop();
                int ans = a*b;
                stack.push(ans);
            }
            else if(tokens[i].equals("/"))
            {
                int a = stack.pop();
                int b = stack.pop();
                int ans = b/a;
                stack.push(ans);
            }
            else
            {
                int num = Integer.parseInt(tokens[i]);
                stack.push(num);
            }
        }
        return stack.peek();
        
    }
}
 