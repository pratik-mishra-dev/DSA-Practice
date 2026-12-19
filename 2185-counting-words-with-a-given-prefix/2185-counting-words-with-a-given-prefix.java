class Solution {
    public int prefixCount(String[] words, String s) {
         int result = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].indexOf(s) == 0) {
                result++;
            }
        }
        return result;
    }
}