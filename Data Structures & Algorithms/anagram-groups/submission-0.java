class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String sortedStr = new String (arr);
            if(!map.containsKey(sortedStr)) map.put(sortedStr, new ArrayList<>());
            map.get(sortedStr).add(new String(str));
        }

        List<List<String>> ans = new ArrayList<>();

        for(List<String> list : map.values()){
            ans.add(list);
        }

        return ans;
    }
}
