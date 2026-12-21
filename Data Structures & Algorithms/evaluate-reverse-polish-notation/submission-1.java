class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk = new Stack<>();
        int res = 0;
        for(String ele: tokens) {
            if(ele.equals("+")) {
                int ele1 = stk.pop();
                int ele2 = stk.pop();
                stk.push(ele1 + ele2);
            } else if(ele.equals("*")) {
                int ele1 = stk.pop();
                int ele2 = stk.pop();
                stk.push(ele1 * ele2);
            } else if(ele.equals("-")) {
                int ele2 = stk.pop();
                int ele1 = stk.pop();
                stk.push(ele1 - ele2);
            } else if(ele.equals("/")) {
                int ele2 = stk.pop();
                int ele1 = stk.pop();
                stk.push(ele1 / ele2);
            } else
                stk.push(Integer.parseInt(ele));
        }
        return stk.pop();
    }
}
