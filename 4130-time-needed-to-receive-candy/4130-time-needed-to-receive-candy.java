class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        numChildren += 1;
        if (numChildren <= 2)
            return 0;

        int ans = -5;

        while (numChildren > 0) {
            ans += 5;
            int total = 0;
            int c = 8;
            int a = 4;

            if (numAdults >= 4) {
                numAdults -= 4;
            } else {
                total += Math.abs(a - numAdults);
                numAdults = 0;
            }

            if (numChildren >= 8) {
                numChildren -= (total + c);
            } else {
                numChildren = 0;
            }
        }
        return ans;
    }
}