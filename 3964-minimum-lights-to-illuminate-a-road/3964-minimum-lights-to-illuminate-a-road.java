
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        // Step 1: Mark the coverage of existing lights
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;

                if (r + 1 < n) {
                    diff[r + 1]--;
                }
            }
        }

        // Step 2: Calculate prefix sum
        int sum = 0;
        int cnt = 0;
        int ans = 0;

        for (int x : diff) {
            sum += x;

            if (sum == 0) {
                cnt++;
            } else {
                // Handle consecutive unlit positions
                ans += (cnt + 2) / 3;
                cnt = 0;
            }
        }

        // Handle remaining unlit positions
        ans += (cnt + 2) / 3;

        return ans;
    }
}
