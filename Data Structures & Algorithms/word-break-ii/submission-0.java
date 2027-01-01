
class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> res = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordDict); // O(1) average lookup
        backtrack(s, 0, dict, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(String s, int start, Set<String> dict,
                           List<String> path, List<String> res) {
        // Used every character, so path is a valid sentence
        if (start == s.length()) {
            res.add(String.join(" ", path));
            return;
        }

        // Try every possible next word beginning at start
        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);

            if (dict.contains(word)) {
                path.add(word);                      // choose
                backtrack(s, end, dict, path, res);  // explore the rest
                path.remove(path.size() - 1);        // un-choose
            }
        }
    }
}