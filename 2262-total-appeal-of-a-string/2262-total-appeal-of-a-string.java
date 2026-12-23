import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        long totalAppeal = 0;
        long currentEndingAppeal = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int charIndex = s.charAt(i) - 'a';
            
            // Substrings ending at i gain +1 distinct character if they start after lastSeen[charIndex]
            currentEndingAppeal += (i - lastSeen[charIndex]);
            totalAppeal += currentEndingAppeal;
            
            lastSeen[charIndex] = i;
        }
        
        return totalAppeal;
    }
}
