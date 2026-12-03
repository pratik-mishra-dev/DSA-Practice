class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();

        for(String k:strs){
            char[] arr=k.toCharArray();
            Arrays.sort(arr);
            String s=new String(arr);

            if(!map.containsKey(s)){
                map.put(s,new ArrayList<>());
            }
            map.get(s).add(k);
        }
        return new ArrayList<>(map.values());
    }
}