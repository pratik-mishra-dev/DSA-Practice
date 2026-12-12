class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;

        for(int ele:nums){
            if(Math.abs(ele)>max1){
                max2=max1;
                 max1=Math.abs(ele);
            }
            else if(Math.abs(ele)>max2) max2=Math.abs(ele);
        }
        return (long)max1*max2*100000;
    }
}