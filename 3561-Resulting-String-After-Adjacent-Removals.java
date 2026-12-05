class Solution {
    private boolean valid(char ch, char top){
        int d = Math.abs(ch - top);
        return d == 1 || d == 25;
    }
    public String resultingString(String s) {
        if(s.length() == 1) return s;

        Deque<Character> st = new ArrayDeque<>();
        st.push(s.charAt(0));
        
        for(int i=1;i<s.length();i++){
            if(!st.isEmpty() && valid(s.charAt(i),st.peek())) {
                st.pop();  
            }
            else st.push(s.charAt(i));
        }
        
        if(st.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}