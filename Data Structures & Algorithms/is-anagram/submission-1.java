class Solution {
    public boolean isAnagram(String s, String t) {
        
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);
        // if(s.length() != t.length()){
        //     return false;
        // }

        // boolean[] used = new boolean[t.length()];

        // for(int i = 0; i < s.length(); i++){
        //     boolean found = false;

        //     for(int j = 0; j < t.length(); j++){
        //         if(!used[j] && s.charAt(i) == t.charAt(j)){
        //             used[j] = true;
        //             found = true;
        //             break;
        //         }
        //     }
        //     if(!found){
        //         return false;
        //     }
        // }
        // return true;
    }
}
