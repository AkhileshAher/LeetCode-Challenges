class Solution {
    public String smallestNumber(String pattern) {
        StringBuilder result = new StringBuilder();
        Stack<Integer> stack = new Stack<>();
        int num = 1;

        for (int i = 0; i <= pattern.length(); i = i + 1) 
        {
            stack.push(num);
            num = num + 1;

            if (i == pattern.length() || pattern.charAt(i) == 'I') 
            {
                while (!stack.isEmpty()) 
                {
                    result.append(stack.pop());
                }
            }
        }
        return result.toString();
    }
}
