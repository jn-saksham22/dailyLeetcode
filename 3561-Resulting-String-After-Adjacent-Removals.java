class Solution {
    private boolean valid(char ch, char top){
        int d = Math.abs(ch - top);
        return d == 1 || d == 25;
    }
    public String resultingString(String s) {
        if(s.length() == 1) return s;

        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()){
            int n = sb.length();
            if(n > 0 && valid(ch, sb.charAt(n-1))) sb.deleteCharAt(n-1);
            
            else sb.append(ch);
        }
        return sb.toString();
    }
}