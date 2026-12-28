class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;

        int[] diff=new int[n];
        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                int min=Math.max(0,i-lights[i]);
                int max=Math.min(n-1,i+lights[i]);

                diff[min]++;
                if(max+1<n) diff[max+1]--;
            }
        }

        int count=0;
        int sum=0;

        for(int i=0;i<n;i++){
            sum+=diff[i];
            if(sum==0){
                count++;
                if(i+1<n) diff[i+1]+=1;
                if(i+3<n) diff[i+3]-=1;
            }

        }
        return count;
    }
}