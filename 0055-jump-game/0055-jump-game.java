class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int max=0;
        int i=0;
        while(i<=max){

            max=Math.max(max,nums[i]+i);
            i++;
            if(max>=n-1) return true;
        
        }
        return max>=n-1?true:false;
    }
}