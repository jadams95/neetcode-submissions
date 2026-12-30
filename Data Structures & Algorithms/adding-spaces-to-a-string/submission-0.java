class Solution {
public String addSpaces(String s, int[] spaces) {
        StringBuilder build = new StringBuilder(s.length() + spaces.length);
        int l = 0; 
        int i = 0; 

        while (i < spaces.length) {
            int j = spaces[i];        
            build.append(s, l, j);    
            build.append(' ');
            l = j;                    
            i++;
        }

        build.append(s, l, s.length());
        return build.toString();
    }
}
