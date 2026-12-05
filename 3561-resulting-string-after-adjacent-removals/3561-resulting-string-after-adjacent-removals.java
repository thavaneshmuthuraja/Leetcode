class Solution {
    public String resultingString(String s) {
       Stack<Character> st=new Stack<>();
       for(int i=0;i<s.length();i++)
       {
        char curr=s.charAt(i);
            if(!st.isEmpty() && (Math.abs(st.peek()-curr)==1 || (curr=='a' && st.peek()=='z') || (curr=='z' && st.peek()=='a')))
            {
                st.pop();
                continue;
            }
                st.push(curr);


       }
       StringBuilder str=new StringBuilder();
       while(!st.isEmpty())
       {
         str.append(st.pop());
       }
       return str.reverse().toString();
    }
}