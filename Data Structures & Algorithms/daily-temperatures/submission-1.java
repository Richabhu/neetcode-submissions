class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int res[] = new int[temperatures.length];
        
        Stack<Pair<Integer,Integer>> stk = new Stack<>();

        for(int i = temperatures.length -1 ; i>= 0; i--) {
            int ele = temperatures[i];
            
            while(!stk.isEmpty() && stk.peek().getKey() <= ele) {
                stk.pop();
            }
            if(stk.isEmpty()) {
                res[i] = 0;
            } else
                res[i] = stk.peek().getValue() - i;
            stk.push(new Pair<>(ele, i));
        }
        return res;
    }
}
