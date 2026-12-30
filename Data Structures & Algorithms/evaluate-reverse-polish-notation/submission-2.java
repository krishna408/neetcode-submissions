class Solution {
    int applyOperation(String op, int x, int y){
        return switch(op){
            case "*" -> x*y;
            case "-" -> x-y;
            case "/" -> x/y;
            case "+" -> x+y;
            default -> 0;
        };
    }

    boolean isOperator(String op){
        if(op.equals("*") || op.equals("+") || op.equals("/") || op.equals("-")) return true;
        return false;
    }

    public int evalRPN(String[] tokens) {
        int res=0;
        Deque<Integer> stk=new ArrayDeque<>();

        for(String str: tokens){
            if(isOperator(str) && stk.size()>1){
                int y=stk.pop();
                int x=stk.pop();
                int temp=applyOperation(str, x, y);
                //System.out.println(x+"-"+y+"-"+temp);
                stk.push(temp);
            }else{
                stk.push(Integer.parseInt(str));
            }
        }
        return stk.peek();
    }
}