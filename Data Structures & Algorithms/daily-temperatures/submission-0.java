class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] res=new int[n];

        Deque<Integer> stk=new ArrayDeque<>();

        for(int i=0;i<n;i++){
            while(!stk.isEmpty() && temperatures[stk.peek()] < temperatures[i]){
                int top=stk.pop();
                res[top]=i-top;
            }
            stk.push(i);
        }
        return res;
    }
}
