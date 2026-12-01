class Solution {

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b, long limit) {
        long g = gcd(a, b);
        long x = a / g;
        if (x > limit / b) {
            return limit + 1;
        }
        return x * b;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a;
        long B = b;
        long C = c;

        long low = 1;
        long high = (long) n * Math.min(A, Math.min(B, C));

        long ab = lcm(A, B, high);
        long bc = lcm(B, C, high);
        long ac = lcm(A, C, high);
        long abc = lcm(ab, C, high);

        while (low < high) {
            long mid = low + (high - low) / 2;
            
            long count = mid / A + mid / B + mid / C 
                    - mid / ab - mid / bc - mid / ac
                    + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }
}
