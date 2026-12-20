class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        for(String operation: operations) {
            if(operation.equals("+")) {
                int ele1 = stack.pop();
                int ele2 = stack.pop();
                stack.push(ele2);
                stack.push(ele1);
                stack.push(ele1 + ele2);
            }
            else if(operation.equals("C")) {
                stack.pop();
            } else if(operation.equals("D")) {
                int ele = stack.peek();
                stack.push(ele * 2);
            } else {
                stack.push(Integer.parseInt(operation));
            }
        }

        int s = 0;
        while(!stack.isEmpty()) {
            s+=stack.pop();
        }
        return s;
    }
}