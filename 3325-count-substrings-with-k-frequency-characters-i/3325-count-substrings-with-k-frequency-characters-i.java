class Solution {
    public int numberOfSubstrings(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int left = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {
            int c = s.charAt(right) - 'a';
            freq[c]++;

            while (freq[c] >= k) {
                count += n - right;
                freq[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return count;
    }
}