class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        
        int[] freq = new int[26];

        for(char ch : s.toCharArray()){
            int idx = ch - 'a';
            freq[idx]++;
        }
        for(char ch : t.toCharArray()){
            int idx = ch - 'a';
            freq[idx]--;
        }

        for(int val : freq){
            if(val != 0) return false;
        }

        return true;
    }
}
