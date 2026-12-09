class Closest Prime Numbers in Range {
    public int[] closestPrimes(int left, int right) {
        boolean[] prime = new boolean[right + 1];

        for (int i = 2; i <= right; i++) {
            prime[i] = true;
        }

        for (int i = 2; i * i <= right; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= right; j += i) {
                    prime[j] = false;
                }
            }
        }

        int prev = -1;
        int ans1 = -1;
        int ans2 = -1;
        int minDiff = Integer.MAX_VALUE;

        for (int i = left; i <= right; i++) {
            if (prime[i]) {
                if (prev != -1 && i - prev < minDiff) {
                    minDiff = i - prev;
                    ans1 = prev;
                    ans2 = i;
                }
                prev = i;
            }
        }

        return new int[]{ans1, ans2};
    }
}