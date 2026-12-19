class Solution {
    public static int countPrefixes(String[] words, String s) {
        int result = 0;
        for (int i = 0; i < words.length; i++) {
            if (s.indexOf(words[i]) == 0) {
                result++;
            }
        }
        return result;
    }
}