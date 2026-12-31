class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int []> stk = new Stack<>();
        int max = 0;
        int n = heights.length;

        for(int i = 0; i<n; i++) {
            int ind = i;
            while(!stk.isEmpty() && stk.peek()[1] > heights[i]) {
                int ele[] = stk.pop(); // ind , height
                ind = ele[0];
                max = Math.max(max, ele[1] * (i - ele[0])); 
            }
            stk.push(new int[]{ind, heights[i]});
        }
        while(!stk.isEmpty()) {
            int ele[] = stk.pop();
            max = Math.max(max , ele[1] * (n - ele[0]));
        }

        return max;
    }
}
