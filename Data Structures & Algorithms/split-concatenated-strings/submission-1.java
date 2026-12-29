class Solution {
    public String splitLoopedString(String[] strs) {
        int arrStrsLen = strs.length;
        for(int i = 0; i < arrStrsLen; i++){
            String rev = reverse(strs[i]);
            if(rev.compareTo(strs[i]) > 0){
                strs[i] = rev;
            }
        }
        String best = "";

        for(int i = 0; i < arrStrsLen; i++){
            StringBuilder build = new StringBuilder();
            for(int j = 1; j < arrStrsLen; j++){
                build.append(strs[(i + j) % arrStrsLen]);
            }
            String others = build.toString();

            String[] directions = {strs[i], reverse(strs[i])};

            for(String s: directions){
                for(int cut = 0; cut < s.length(); cut++){
                    String candidate = s.substring(cut) + others + s.substring(0, cut);
                    if(candidate.compareTo(best) > 0){
                        best = candidate;
                    }
                }
            }
        }
        return best;
    }

    private String reverse(String str) {
        char[] res = str.toCharArray();
        int l = 0;
        int r = res.length - 1;
        while (l < r) {
            char temp = res[l];
            res[l] = res[r];
            res[r] = temp;
            l++;
            r--;
        }
        return new String(res);
    }


}
