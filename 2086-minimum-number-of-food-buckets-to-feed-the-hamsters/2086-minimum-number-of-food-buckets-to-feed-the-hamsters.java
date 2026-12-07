class Solution {
    public int minimumBuckets(String hamsters) {

        int n = hamsters.length();
        int buckets = 0;

        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Left side already has a bucket
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Place bucket on right if possible
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                }

                // Otherwise, place bucket on left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                }

                // Neither side is available
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}