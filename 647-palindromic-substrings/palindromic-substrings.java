
class Solution {

    public int countSubstrings(String s) {

        int count = 0;
        int n= s.length();
        for (int i = 0; i < n; i++) {

            // Case 1: Odd-length palindromes
            count += expandAround(s, i, i);

            // Case 2: Even-length palindromes
            count += expandAround(s, i, i + 1);
        }

        return count;
    }

    private int expandAround(String s, int i, int j) {

        int count = 0;

        while (i >= 0 &&
               j < s.length() &&
               s.charAt(i) == s.charAt(j)) {

            // Found one palindrome
            count++;

            // Expand outward
            i--;
            j++;
        }

        return count;
    }
}
