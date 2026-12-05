class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int l = 0; 
        int len = 0;
        int start = 0;

        for(int r = 0; r<s.length(); r++){
            char c = s.charAt(r);
            while(set.contains(c)){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(c);
            if((r-l+1) > len){
                start = l;
                len = r-l+1;
            }
        }
        return len;
    }
}