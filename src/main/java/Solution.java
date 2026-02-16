class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for (int i = 32; i >= 0; i--) {
            if ((n & (1 << i)) != 0) {
                res |= 1 << 31 - i;
            }
        }
        return res;
    }
}