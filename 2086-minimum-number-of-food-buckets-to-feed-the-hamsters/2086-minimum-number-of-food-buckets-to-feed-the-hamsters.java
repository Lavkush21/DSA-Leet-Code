class Solution {
    public int minimumBuckets(String hamsters) {
        int buckets = 0;
        int n = hamsters.length();
        
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prioritize placing a bucket to the right (i + 1)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Skip i + 1 (bucket) and i + 2 (already fed by this bucket)
                    i += 2; 
                } 
                // Otherwise, place a bucket to the left (i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // No adjacent empty space available
                else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}
