class Solution {
    public int minCharacters(String a, String b) {
        int lenA = a.length();
        int lenB = b.length();

        int[] countA = new int[26];
        int[] countB = new int[26];

        for (int i = 0; i < lenA; i++) {
            countA[a.charAt(i) - 'a']++;
        }
        for (int i = 0; i < lenB; i++) {
            countB[b.charAt(i) - 'a']++;
        }

        int ans = Integer.MAX_VALUE;

        // Condition 3: both a and b consist of only one distinct letter
        for (int c = 0; c < 26; c++) {
            ans = Math.min(ans, lenA + lenB - countA[c] - countB[c]);
        }

        int prefA = 0;
        int prefB = 0;

        // Conditions 1 & 2: i is the max allowed letter in the smaller string (0..24)
        for (int i = 0; i < 25; i++) {
            prefA += countA[i];
            prefB += countB[i];

            // Condition 1: every letter in a < every letter in b
            int cond1 = (lenA - prefA) + prefB;
            // Condition 2: every letter in b < every letter in a
            int cond2 = (lenB - prefB) + prefA;

            ans = Math.min(ans, Math.min(cond1, cond2));
        }

        return ans;
    }
}