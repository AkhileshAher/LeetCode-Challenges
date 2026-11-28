class Solution {

    public static int squareOfDigits(int n) {
        int sum = 0;
        while(n > 0) {
            sum += (n%10) * (n%10);
            n = n/10;
        }
        return sum;
    }

    public boolean isHappy(int n) {
        int sp = n;
        int fp = n;
        while(fp != 1) {
            sp = squareOfDigits(sp);
            fp = squareOfDigits(fp);
            fp = squareOfDigits(fp);

            if(sp == fp && sp != 1) {
                return false;
            }
        }
        return true;
    }
}