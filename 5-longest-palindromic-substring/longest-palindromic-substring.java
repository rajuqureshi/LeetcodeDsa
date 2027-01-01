class Solution {

    public String longestPalindrome(String s) {

        int start = 0;
        int maxLength = 1;

        for (int i = 0; i < s.length(); i++) {

            // Case 1: Odd length palindrome
            int oddLength = expandAroundCenter(s, i, i);

            // Case 2: Even length palindrome
            int evenLength = expandAroundCenter(s, i, i + 1);

            // Find the maximum length
            int currentLength = Math.max(oddLength, evenLength);

            if (currentLength > maxLength) {

                maxLength = currentLength;

                start = i - (currentLength - 1) / 2;
            }
        }

        return s.substring(start, start + maxLength);
    }

    private int expandAroundCenter(String s, int left, int right) {

        while (left >= 0 &&
               right < s.length() &&
               s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        // Calculate palindrome length
        return right - left - 1;
    }
}