class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length() != t.length()){
            return false;
        }

        int[] count = new int[26];

        for(int i=0; i < s.length(); i++){
            int c = s.charAt(i) - 'a';
            int cc= t.charAt(i) - 'a';
            count[c]++;
            count[cc]--;
        }

        for(int x: count){
            if(x != 0) return false;
        }
        return true;
        // char[] a = s.toCharArray();
        // char[] b = t.toCharArray();
        // Arrays.sort(a);
        // Arrays.sort(b);

        // return Arrays.equals(a,b);
    }
}
