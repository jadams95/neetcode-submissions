class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12) return res;

        // start from the right end of the string
        backtrack(res, s, s.length(), new ArrayDeque<>());
        return res;
    }

    // end   = exclusive right boundary of the unprocessed part, s[0..end)
    // parts = segments chosen so far, kept in left-to-right order
    private void backtrack(List<String> res, String s, int end, Deque<String> parts) {
        // base case: 4 segments chosen
        if (parts.size() == 4) {
            if (end == 0) {                       // used every character
                res.add(String.join(".", parts));
            }
            return;
        }

        // pruning: the remaining chars must fit into the remaining segments (1-3 chars each)
        int remainingParts = 4 - parts.size();
        if (end < remainingParts || end > remainingParts * 3) return;

        // try the last 1, 2, or 3 characters as the next segment (from the right)
        for (int len = 1; len <= 3 && end - len >= 0; len++) {
            String seg = s.substring(end - len, end);
            if (!isValid(seg)) continue;

            parts.addFirst(seg);                  // choose (prepend, since we go right-to-left)
            backtrack(res, s, end - len, parts);  // explore
            parts.removeFirst();                  // un-choose
        }
    }

    private boolean isValid(String seg) {
        // no leading zeros, except "0" by itself
        if (seg.length() > 1 && seg.charAt(0) == '0') return false;
        int val = Integer.parseInt(seg);
        return val >= 0 && val <= 255;
    }
}