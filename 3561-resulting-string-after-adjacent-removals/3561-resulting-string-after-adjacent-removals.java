class Solution {
    public String resultingString(String s) {
        int n=s.length();
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<n;i++)
        {
            char  ch=s.charAt(i);
            if(!stack.isEmpty() && ((ch=='a' && stack.peek()=='z')||(ch=='z' && stack.peek()=='a') || ((int)stack.peek()==ch+1) || ((int)stack.peek()==ch-1)))
            {
                stack.pop();
            }
            else{
                stack.push(ch);
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!stack.isEmpty())
        {
            sb.insert(0,stack.pop());
        }
        return sb.toString();
    }
}