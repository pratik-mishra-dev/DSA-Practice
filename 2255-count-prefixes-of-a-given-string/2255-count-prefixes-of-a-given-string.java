class Solution {
    public int countPrefixes(String[] words, String s) {
        HashSet<String> set=new HashSet<>();
        String a="";
        for(int i=0;i<s.length();i++){
            a+=s.charAt(i);
            set.add(a);
        }
        int count=0;
        for(int i=0;i<words.length;i++){
            if(set.contains(words[i])) count++;
        }
        return count;
    }
}