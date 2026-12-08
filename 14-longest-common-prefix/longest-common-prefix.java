class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        // Iterate over each character index of the first string
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);

            // Check the same index in all other strings
            for (int j = 1; j < strs.length; j++) {
                // Stop if we exceed string j's length or find a mismatch
                if (i == strs[j].length() || strs[j].charAt(i) != c) {
                    return strs[0].substring(0, i);
                }
            }
        }

        // If the loop finishes, the entire first string is the prefix
        return strs[0];
    }
}