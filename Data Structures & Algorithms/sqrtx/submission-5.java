class Solution {
    public int mySqrt(int x) {
        if (x <= 0) return 0;
        long s = 1, e = x;
        while (s <= e) {
            long m = s + (e - s) / 2;
            if (m * m == x) return (int) m;
            if (m * m > x) {
                e = m - 1;
            } else {
                s = m + 1;
            }
        }
        return (int) e;
    }
}