class Solution {
    public long appealSum(String s) {
        long total = 0;
        int n = s.length();

        int[] last = new int[26];

        // Initially, no character has appeared
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long appeal = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            appeal += i - last[ch];

            total += appeal;

            last[ch] = i;
        }

        return total;
    }
}
