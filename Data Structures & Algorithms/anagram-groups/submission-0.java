class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String, List<String>> groups = new HashMap<>();

        for(int i=0; i<strs.length; i++){
            String value = strs[i]; // "act"

            char[] chars = value.toCharArray(); // ["a", "c", "t"];
            Arrays.sort(chars); 
            String sortedValue = new String(chars);

            groups.putIfAbsent(sortedValue, new ArrayList<>());
            groups.get(sortedValue).add(value);
        }
        return new ArrayList<>(groups.values());
    }

}
