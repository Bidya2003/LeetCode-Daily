class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> oth = new HashMap<>();

        for(char c : t.toCharArray()){
            // if(!oth.containsKey(c)){
            //     oth.put(c,0);
            // }
            oth.put(c, oth.getOrDefault(c,0) + 1);
        }

        for(char c : s.toCharArray()){
            if(!oth.containsKey(c))
                return false;

            oth.put(c, oth.get(c) - 1);

            if(oth.get(c) == 0){
                oth.remove(c);
            }
        }

        return oth.isEmpty();
    }
}