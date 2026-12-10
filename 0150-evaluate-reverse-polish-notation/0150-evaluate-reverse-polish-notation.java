class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<tokens.length;i++){
            String s=tokens[i];

            if(s.equals("+")){
                int ans=st.pop()+st.pop();
                st.push(ans);
            }
            else if(s.equals("-")){
                int x=st.pop();
                int y=st.pop();
                int ans=y-x;
                st.push(ans);
                
            }
            else if(s.equals("*")){
                int ans=st.pop()*st.pop();
                st.push(ans);
            }
            else if(s.equals("/")){
                 int x=st.pop();
                int y=st.pop();
                int ans=y/x;
                st.push(ans);
            }
            else{
                int x=Integer.parseInt(s);
                st.push(x);
            }
        }
        return st.pop();
    }
}