class Solution {
    public int lengthOfLongestSubstring(String s) {
        int c = 0;
        
        for(int i = 0; i<s.length(); i++){
           boolean [] v = new boolean[128];
           for(int j = i ; j<s.length();j++){
            char ch = s.charAt(j);
            if(v[ch]){
                break;
            }
            v[ch]=true;
            c = Math.max(c , j-i+1);
           }
        }
        return c;
    }
}