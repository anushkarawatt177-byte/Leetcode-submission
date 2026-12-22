
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Store frequencies of present characters
        int[] count = new int[26];
        int n = 0;

        for (int f : freq) {
            if (f > 0) {
                count[n++] = f;
            }
        }

        // Already at most k distinct characters
        if (n <= k) {
            return 0;
        }

        // Sort frequencies
        Arrays.sort(count, 0, n);

        // Delete least frequent characters
        int ans = 0;

        for (int i = 0; i < n - k; i++) {
            ans += count[i];
        }

        return ans;
    }
}
