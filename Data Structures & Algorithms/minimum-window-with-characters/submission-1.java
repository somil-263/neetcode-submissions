class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        int count = t.length();

        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int left = 0;
        int ans = Integer.MAX_VALUE;
        int f = -1;
        int e = -1;

        for(int right = 0; right < s.length(); right++){
            char ch = s.charAt(right);
            if(map.containsKey(ch)){
                if(map.get(ch) > 0) count--;
                map.put(ch, map.get(ch)-1);
            }

            while(count == 0){
                if(ans > right - left + 1){
                    ans = Math.min(ans, right - left + 1);
                    f = left;
                    e = right;
                }

                char c = s.charAt(left);
                if(map.containsKey(c)){
                    if(map.get(c) == 0) count++;
                    map.put(s.charAt(left), map.get(s.charAt(left)) + 1);
                }
                left++;
            }
        }

        return f == -1 ? "" : s.substring(f, e+1);
    }
}
