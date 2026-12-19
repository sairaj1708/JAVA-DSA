class Solution {
    public int countSubarrays(int[] nums) {
        int n = nums.length;
        int[][] pairs = new int[n][2];
        
        for (int i = 0; i < n; i++) {
            pairs[i][0] = nums[i];
            pairs[i][1] = i;
        }

        Arrays.sort(pairs, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        int validCount = 0;
        for (int i = 1; i < n; i++) {
            if (pairs[i][0] == pairs[i - 1][0]) {
                validCount++;
            }
        }

        return validCount;
    }
}