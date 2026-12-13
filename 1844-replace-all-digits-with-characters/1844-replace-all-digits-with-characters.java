class Solution {
    public String replaceDigits(String s) {
        StringBuffer sb=new StringBuffer();

        for(int i=0;i<s.length();i+=2){
            sb.append(s.charAt(i));
           if(i+1<s.length()){
             int x=(int)s.charAt(i);
            int y=s.charAt(i+1)-'0';

            x+=y;
            sb.append((char)x);
           }
             
        }
        return sb.toString();
    }
}