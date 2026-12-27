class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while(i < j){
            while(i < j && !Character.isLetterOrDigit(s.charAt(i))){
                i++;
            }
            char chi = s.charAt(i);

            while(i < j && !Character.isLetterOrDigit(s.charAt(j))){
                j--;
            }
            char chj = s.charAt(j);

            if(Character.toLowerCase(chi) != Character.toLowerCase(chj)) return false;
            i++;
            j--;
        }

        return true;
    }
}