class Solution {

    static class Pair {
        int count;
        char ch;
        Pair(char ch, int count) {
            this.count = count;
            this.ch = ch;
        }
    }

    public String removeDuplicates(String s, int k) {
        
        int n = s.length();

        Stack<Pair> stack = new Stack<>();

        for(int i=0;i<n;i++) {
            char ch = s.charAt(i);
            
            if(!stack.isEmpty() && stack.peek().ch == ch ) {
                Pair p = stack.peek();
                if(p.count == k-1) {
                    stack.pop();
                } else {
                    p.count++;
                }
                continue;
            }

            if(stack.isEmpty() || stack.peek().ch != ch) {
                stack.push(new Pair(ch,1));
            }
        }

        StringBuilder sb = new StringBuilder("");
        while(!stack.isEmpty()) {
            Pair p = stack.pop();
            for(int i=0;i<p.count;i++) {
                sb.append(p.ch);
            }
        }
        return sb.reverse().toString();
    }
}