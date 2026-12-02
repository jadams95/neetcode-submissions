class Solution {
    public String mergeAlternately(String word1, String word2) {
        int l = 0, r = 0;
        StringBuilder build = new StringBuilder();
        // invariant 
        while(l < word1.length() || r < word2.length()){
           if(l == word1.length()){
                build.append(word2.charAt(r));
                r++;
           } else if(r == word2.length()){
                build.append(word1.charAt(l));
                l++;
           } else {
            build.append(word1.charAt(l));
            build.append(word2.charAt(r));
            l++;
             r++;
           }

        }

        return build.toString();
    }
}