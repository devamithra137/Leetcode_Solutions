class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int i = 0;
        int count = 0;  // Count of food buckets

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {

                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    // Place bucket on the right.
                    // It can also feed the hamster at i+2.
                    count++;
                    i += 3;

                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    // Right side unavailable, use left side.
                    count++;
                    i++;

                } else {
                    // Neither side has an empty index.
                    return -1;
                }

            } else {
                i++;
            }
        }

        return count;
    }
}