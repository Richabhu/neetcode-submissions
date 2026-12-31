class Solution {
    public String decodeString(String s) {
        Stack<String> stk = new Stack<>();
        
        for(int i = 0; i<s.length(); i++) {

            char c = s.charAt(i);
            if(c == '['){
                stk.push("[");
            }
            else if(c >= '0' && c <= '9') {
                int j = i;
                while(s.charAt(j) >= '0' && s.charAt(j) <= '9') {
                    j++;
                }
                stk.push(s.substring(i, j));
                i = j -1; 
            } else if(c == ']') {
                // pop from stack until [
                StringBuffer str = new StringBuffer();
                while(!stk.isEmpty() && !stk.peek().equals("[")) {
                    str.insert(0, stk.pop());
                }
               
                while(!stk.isEmpty() && stk.peek().equals("["))
                    stk.pop(); 
                int freq = Integer.parseInt(stk.pop());
                StringBuffer sfreq = new StringBuffer();
                for(int k = 0; k<freq; k++) {
                    sfreq.append(str);
                }
                stk.push(new String(sfreq));
            } else {
                int j = i;
                while(j < s.length () && s.charAt(j) != '[' && s.charAt(j) != ']' && !(s.charAt(j) >= '0' && s.charAt(j) <= '9')) {
                    j++;
                }
                stk.push(s.substring(i, j));
                i = j - 1;
            }

            
        }
        // System.out.println(stk);
        StringBuffer res = new StringBuffer();
        while(!stk.isEmpty()) {
            res.insert(0, stk.pop());
        }
        return new String(res);
    }
}