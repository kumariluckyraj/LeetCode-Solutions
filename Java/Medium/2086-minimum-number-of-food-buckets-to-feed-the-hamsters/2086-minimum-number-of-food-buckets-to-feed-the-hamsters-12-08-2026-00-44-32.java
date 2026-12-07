class Solution {
    public int minimumBuckets(String hamsters) {

        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();

        int count = 0;

        for(int i = 0; i < n; i++) {

            if(arr[i] == 'H') {

                // Check if left side already has a bucket
                if(i > 0 && arr[i-1] == 'B') {
                    continue;
                }

                // Try placing bucket on the right
                if(i < n-1 && arr[i+1] == '.') {
                    arr[i+1] = 'B';
                    count++;
                }

                // Try placing bucket on the left
                else if(i > 0 && arr[i-1] == '.') {
                    arr[i-1] = 'B';
                    count++;
                }

                // No possible position
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}