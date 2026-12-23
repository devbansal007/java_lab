class Solution {
    public int calPoints(String[] s) {
        Stack<Integer> stack = new Stack<>();
        for(String op: s){
            if(op.equals("C")){
                stack.pop();
            }else if(op.equals("D")){
                stack.push(stack.peek()*2);
            }else if(op.equals("+")){
                int a = stack.pop();
                int b = stack.peek();
                stack.push(a);
                stack.push(a+b);
            }else{
                stack.push(Integer.parseInt(op));
            }
        }
        int ans =0;
        while(!stack.empty())
        {
            ans+=stack.pop();
        }
        return ans;
    }
}
