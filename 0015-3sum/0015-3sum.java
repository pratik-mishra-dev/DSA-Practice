class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;

        HashSet<List<Integer>> set=new HashSet<>();

        for(int i=0;i<n;i++){
            HashSet<Integer> s=new HashSet<>();
            for(int j=i+1;j<n;j++){
                int third=-(nums[i]+nums[j]);
                if(s.contains(third)){
                    List<Integer> l=new ArrayList<>();
                    l.add(nums[i]);
                     l.add(nums[j]);
                      l.add(third);
                    Collections.sort(l);
                    set.add(l);
                }
                s.add(nums[j]);
            }
        }
        return new ArrayList<>(set);
    }
}