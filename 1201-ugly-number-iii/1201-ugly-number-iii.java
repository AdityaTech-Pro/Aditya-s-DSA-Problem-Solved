class Solution {
    // Euclidean algorithm to find Greatest Common Divisor
    private long gcd(long a, long b) {
        if (a == 0) return b;
        if (b == 0) return a;
        return gcd(b % a, a);
    }

    // Safe LCM: returns `limit + 1` if LCM would exceed `limit` or overflow
    private long lcm(long a, long b, long limit) {
        if (a > limit || b > limit) return limit + 1;
        long g = gcd(a, b);
        long reduced = a / g;
        if (reduced > limit / b) {
            return limit + 1;
        }
        return reduced * b;
    }

    // Counts how many ugly numbers are <= x using Inclusion-Exclusion
    public long countUgly(long x, long a, long b, long c) {
        long ab = lcm(a, b, x);
        long bc = lcm(b, c, x);
        long ac = lcm(a, c, x);
        long abc = lcm(ab, c, x);

        return (x / a) + (x / b) + (x / c)
             - (x / ab) - (x / bc) - (x / ac)
             + (x / abc);
    }


    // Optimal Java solution
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = countUgly(mid, a, b, c);

            if (count >= n) {
                high = mid; // Enough numbers found -> try smaller `mid` 
            } else {
                low = mid + 1; // Not enough yet -> search bigger numbers 
            }
        }

        return (int) low;

    }

}