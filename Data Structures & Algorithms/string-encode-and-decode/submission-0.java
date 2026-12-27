class Solution {

    public String encode(List<String> strs) {
        if(strs.size() == 0) return "";

        StringBuilder sb = new StringBuilder();

        for(String str : strs){
            int len = str.length();
            sb.append(len).append(',');
        }
        sb.append('#');

        for(String str : strs){
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        if(str.length() == 0) return new ArrayList<>();

        List<String> ans = new ArrayList<>();
        List<Integer> sizes = new ArrayList<>();

        int i = 0;
        while(str.charAt(i) != '#'){
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i) != ','){
                sb.append(str.charAt(i));
                i++;
            }

            sizes.add(Integer.parseInt(sb.toString()));
            i++;
        }
        i++;

        for(int sz : sizes){
            ans.add(str.substring(i, i+ sz));
            i += sz;
        }

        return ans;
    }
}
