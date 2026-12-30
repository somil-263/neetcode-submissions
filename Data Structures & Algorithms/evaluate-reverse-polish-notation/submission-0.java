class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> operand = new Stack<>();

        for(String token : tokens){
            if(token.equals("+")){
                operand.push(operand.pop() + operand.pop());
            } else if(token.equals("-")){
                operand.push(-1 * operand.pop() + operand.pop());
            } else if(token.equals("*")){
                operand.push(operand.pop() * operand.pop());
            } else if(token.equals("/")){
                int a = operand.pop();
                int b = operand.pop();
                operand.push(b / a);
            } else operand.push(Integer.parseInt(token));
        }

        return operand.peek();
    }
}
