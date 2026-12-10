class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<operations.length;i++){
            int ind=map.get(operations[i][0]);

            nums[ind]=operations[i][1];

            map.put(operations[i][1],ind);
        }
        return nums;
    }
}