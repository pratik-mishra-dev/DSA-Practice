class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(st.isEmpty()) st.push(c);
            else if((c=='a' && st.peek()=='z') || (c=='z' && st.peek()=='a')) st.pop();
            else{
                if(Math.abs(c-st.peek())==1) st.pop();
                else st.push(c);
            }
        }
        StringBuilder sb =new StringBuilder("");
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}