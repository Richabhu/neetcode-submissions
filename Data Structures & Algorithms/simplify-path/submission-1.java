class Solution {
    public String simplifyPath(String path) {
        StringBuffer str = new StringBuffer();

        Stack<StringBuffer> stack = new Stack<>();

        for(int i = 0; i<path.length(); i++) {
            char c = path.charAt(i);

            
            if(c == '/') {
                int j = i;
                while(j < path.length() &&  path.charAt(j) == '/') {
                    j++;
                } 
                i = j-1;
            } else if(c == '.') {
                int j = i;
                 while(j < path.length() &&  path.charAt(j) != '/') {
                    j++;
                } 
                if(j -i == 1) {
                    continue;
                } else if(j - i == 2) {
                    if(!stack.isEmpty()) {
                        stack.pop();
                    } 
                    i = j -1;
                } else {
                   
                    stack.push(new StringBuffer(path.substring(i, j)));
                    i = j-1;
                }
            } else {
                int j = i;
                while(j < path.length() && path.charAt(j) != '/') {
                    j++;
                }
                stack.push(new StringBuffer(path.substring(i, j)));
                i = j-1;
            }
        }
        while(!stack.isEmpty()) {
            str.append(stack.pop().reverse());
            str.append("/");
        }
        return !str.isEmpty() ? new String(str.reverse()): "/";
    }
}