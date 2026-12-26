class Solution {
    public int subarraysOfNum(int[] arr) {
          final int MOD = 1_000_000_007;
        int even = 1, odd = 0;   // empty prefix (sum 0) even hai
        int parity = 0;          // 0 = even, 1 = odd
        int ans = 0;

        for (int num : arr) {
            parity ^= num & 1;   // odd number aaye to parity flip

            if (parity == 1) {
                ans = (ans + even) % MOD;
                odd++;
            } else {
                ans = (ans + odd) % MOD;
                even++;
            }
        }

        return ans;
    }
    public int numOfSubarrays(int[] arr) {
        return subarraysOfNum(arr);
    }
}