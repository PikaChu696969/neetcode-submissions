class Solution {
    public char repeatedCharacter(String s) {
        Map<Character, Integer> count = new HashMap<>();

        for(char c : s.toCharArray()){
            count.put(c, count.getOrDefault(c, 0) + 1);
             
             if(count.get(c) == 2) {
                return c;
             }
        }
        return ' ';
        // Set<Character> seen = new HashSet<>();

        // for(char c : s.toCharArray()){
        //     if(seen.contains(c)){
        //         return c;
        //     }
        //     seen.add(c);
        // }
        // return ' ';
    }
}
