
class Solution {
    long ab,bc,ca,abc;
    public long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    public long check(long n, int a, int b, int c) {

        long val= n / a + n / b + n / c
                - n / ab - n / bc - n / ca
                + n / abc;
        return val;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long l = 1;
        long r = 2_000_000_000L;
        long ans = 0;

         ab = lcm(a, b);
         bc = lcm(b, c);
         ca = lcm(c, a);
         abc = lcm(ab, c);

        while (l <= r) {
            long mid = l + (r - l) / 2;

            long val = check(mid, a, b, c);

            if (val >= n) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return (int) ans;
    }
}
