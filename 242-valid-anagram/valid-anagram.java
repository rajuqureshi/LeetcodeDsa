class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] count = new int[26];

        // Increment for s, decrement for t in a single pass
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        // If they are anagrams, all counts must return to 0
        for (int c : count) {
            if (c != 0) return false;
        }

        return true;
    }
}