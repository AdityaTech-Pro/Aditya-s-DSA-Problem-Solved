class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int t = 0;

        for (String sub : words) {
            if (s.startsWith(sub)) {
                s = s.substring(sub.length());
                t++;

                if (s.isEmpty()) {
                    return true;
                }
            } else {
                return false;
            }
        }

        return false;
    }
}