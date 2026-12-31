class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=edges.length;

        for(int i=0;i<n;i++){
            int a=edges[i][0];
            int b=edges[i][1];

                map.put(a,map.getOrDefault(a,0)+1);
                 map.put(b,map.getOrDefault(b,0)+1);

                 if(map.get(a)>1) return a;
                  if(map.get(b)>1) return b; 
        }
        return 1;
    }
}