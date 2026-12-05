class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            int len = stack.length();
            if (len > 0) {
                char top = stack.charAt(len - 1);
                int diff = Math.abs(top - c);
                // Check if adjacent in circular alphabet ('a'-'b' -> 1, 'a'-'z' -> 25)
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(len - 1);
                    continue;
                }
            }
            stack.append(c);
        }

        return stack.toString();
    }
}
