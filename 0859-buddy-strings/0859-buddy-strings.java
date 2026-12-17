class Solution {
    public boolean buddyStrings(String s, String goal) {
        if (s.length() != goal.length()) {
            return false;
        }

        if (s.equals(goal)) {
            return checkFreq(s);
        }

        int[] index = new int[2];
        int diffCount = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != goal.charAt(i)) {
                if (diffCount == 2) {
                    return false;
                }
                index[diffCount++] = i;
            }
        }

        if (diffCount != 2) {
            return false;
        }

        return s.charAt(index[0]) == goal.charAt(index[1]) &&
               s.charAt(index[1]) == goal.charAt(index[0]);
    }

    private boolean checkFreq(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            freq[idx]++;
            if (freq[idx] > 1) {
                return true;
            }
        }
        return false;
    }
}