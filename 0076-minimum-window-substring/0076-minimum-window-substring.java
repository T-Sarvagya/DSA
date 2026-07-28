class Solution {
    public String minWindow(String s, String t) {
        if (s.length() == 0 || t.length() == 0) return "";

        // Frequency map for characters in t
        int[] freq = new int[128];
        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0, right = 0;
        int required = t.length();
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {
            char r = s.charAt(right);
            // If character in s is part of t, decrease required
            if (freq[r] > 0) {
                required--;
            }
            freq[r]--;
            right++;

            // When we have all characters (a valid window)
            while (required == 0) {
                // Update minimum window length and starting position
                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }
                
                // Now, try to shrink the window from the left
                char l = s.charAt(left);
                
                // Add the character back to our frequency map
                freq[l]++;
                
                // If the frequency becomes > 0, it means we just removed a character 
                // that is strictly required to match string 't'
                if (freq[l] > 0) {
                    required++;
                }
                
                left++;
            }
        }

        // If minLen was never updated, no valid window exists
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}