class Solution {
    public int bulbSwitch(int n) {
        if(n==0) return 0;
      int count=1;
        for(int i=4;i<=n;i++){
            double x=Math.sqrt(i);
            int y=(int)Math.sqrt(i);
            if(y==x) count++;
        }
        return count;
    }
}