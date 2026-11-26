class Solution {

    public static String getActual(String input) {
        StringBuilder sb = new StringBuilder();
        int hashCount = 0;
        int n = input.length();
        for(int i = n-1;i >= 0;i--) {
            if(input.charAt(i) == '#') {
                hashCount++;
                continue;
            }

            if(hashCount > 0) {
                hashCount--;
               continue; 
            } else {
                sb.insert(0,input.charAt(i));
            }
        }
        return sb.toString();
    }

    public boolean backspaceCompare(String s, String t) {
        return getActual(s).equals(getActual(t));
    }
}