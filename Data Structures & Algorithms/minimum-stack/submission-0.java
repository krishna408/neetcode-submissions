class MinStack {

    List<Integer> stack;
    int minValue;
    int minIdx;

    public MinStack() {
        stack=new ArrayList<>();
        minValue=Integer.MAX_VALUE;
        minIdx=-1;
    }
    
    public void push(int val) {
        stack.add(val);
        if(minValue>val){
            minValue=val;
            minIdx=stack.size()-1;
        }
    }
    
    public void pop() {
        int idx=stack.size()-1;
        stack.removeLast();

        if(idx==minIdx){
            minValue=Integer.MAX_VALUE;
            minIdx=-1;
            for(int i=0;i<stack.size();i++){
                if(minValue>stack.get(i)){
                    minValue=stack.get(i);
                    minIdx=i;
                }
            }
        }
    }
    
    public int top() {
        return stack.getLast();
    }
    
    public int getMin() {
        return minValue;
    }
}
