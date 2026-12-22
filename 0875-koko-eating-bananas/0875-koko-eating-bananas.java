
class Solution {

    int maxi(int[] arr) {
        int m = arr[0];

        for (int a : arr) {
            m = Math.max(a, m);
        }

        return m;
    }

    long f(int mid, int[] piles) {
        long total = 0;

        for (int a : piles) {
            total += (a + mid - 1) / mid;
        }

        return total;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = maxi(piles);
        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long total = f(mid, piles);

            if (total <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
