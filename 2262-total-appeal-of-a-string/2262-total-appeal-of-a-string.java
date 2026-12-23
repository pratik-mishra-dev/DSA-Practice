class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long result=0;

       int[] arr=new int[26];
       Arrays.fill(arr,-1);

       for(int i=0;i<n;i++){
        int prev_ind=arr[s.charAt(i)-'a'];

        result+=((long)(i-prev_ind)*(n-i));
        arr[s.charAt(i)-'a']=i;
       }
       return result;
    }
}