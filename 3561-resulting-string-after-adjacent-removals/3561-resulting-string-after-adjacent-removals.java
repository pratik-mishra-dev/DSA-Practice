class Solution {
    public String resultingString(String s) {
        StringBuilder sb =new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            int l=sb.length();

            if(l>0){
                int diff=Math.abs(c-sb.charAt(l-1));
                if(diff==1 || diff==25){
                    sb.deleteCharAt(l-1);
                    continue;
                }
                
            } 
            sb.append(c);
        }
       
        return sb.toString();
    }
}