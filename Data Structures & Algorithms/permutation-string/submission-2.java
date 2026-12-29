class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len = s1.length();
        int n = s2.length();

        if(len > n) return false;

        char[] arr = s1.toCharArray();
        Arrays.sort(arr);

        String sortedS1 = new String(arr);

        for(int i=0; i<=n-len; i++){
            String subs = s2.substring(i, i+len);

            char[] arr1 = subs.toCharArray();
            Arrays.sort(arr1);
            String str = new String(arr1);
            if(sortedS1.equals(str)) return true;
        }

        return false;
    }
}
