class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n=s.length();
        int m=sub.length();

        HashMap<Character,HashSet<Character>> map=new HashMap<>();

        for(int i=0;i<mappings.length;i++){
            char from=mappings[i][0];
            char to=mappings[i][1];

            if(map.containsKey(from)){
                map.get(from).add(to);
            }
            else{
                HashSet<Character> set=new HashSet<>();
                set.add(to);
                map.put(from,set);
            }
        }

        for(int i=0;i<=n-m;i++){
            boolean flag=true;
            for(int j=0;j<m;j++){
                char c1=sub.charAt(j);
                char c2=s.charAt(i+j);

                if(c1!=c2 && (!map.containsKey(c1) || !map.get(c1).contains(c2))){
                    flag=false;
                    break;
                }
            }
            if(flag) return true;
        }
        return false;
    } 
}