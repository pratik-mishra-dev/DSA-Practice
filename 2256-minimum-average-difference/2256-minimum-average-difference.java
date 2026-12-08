class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int ele:nums) sum+=ele;

        long left_sum=0,right_sum=sum;

        long ans=Long.MAX_VALUE;
        int ind=0;

        for(int i=0;i<n;i++){
            left_sum+=nums[i];
            right_sum-=nums[i];

            long x=left_sum/(i+1);
            long y=(i==n-1) ? 0 : right_sum/(n-1-i);

            long diff=Math.abs(x-y);

            if(diff<ans){
                ans=diff;
                ind=i;
            }
        }
        return ind;

    }
}