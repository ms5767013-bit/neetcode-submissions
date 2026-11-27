class Solution {
    public boolean isPalindrome(String s) {
        char[] cleaned = new char[s.length()];
        int len = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                cleaned[len++] = Character.toLowerCase(c);
            }
        }

        int left = 0;
        int right = len - 1;

        while (left < right) {
            if (cleaned[left] != cleaned[right]) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}