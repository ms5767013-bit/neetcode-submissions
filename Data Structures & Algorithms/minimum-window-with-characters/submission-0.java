

class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (n > m) {
            return "";
        }

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : t.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        int requiredCount = n;
        int i = 0, j = 0;
        int minWindowSize = Integer.MAX_VALUE;
        int startIndex = 0;

        while (j < m) {
            char ch = s.charAt(j);

            if (freq.getOrDefault(ch, 0) > 0) {
                requiredCount--;
            }
            freq.put(ch, freq.getOrDefault(ch, 0) - 1);

            while (requiredCount == 0) {
                int currWindowSize = j - i + 1;
                if (currWindowSize < minWindowSize) {
                    minWindowSize = currWindowSize;
                    startIndex = i;
                }

                char leftChar = s.charAt(i);
                freq.put(leftChar, freq.get(leftChar) + 1);

                if (freq.get(leftChar) > 0) {
                    requiredCount++;
                }
                i++;
            }

            j++;
        }

        return minWindowSize == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + minWindowSize);
    }
}