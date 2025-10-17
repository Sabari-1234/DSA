package org.example;

public class PolindromeSubstring {
        int start = -1;
        int maxLength = 0;

        public static void main(String[] args) {
            PolindromeSubstring obj = new PolindromeSubstring();
            String s = "cbbd";
            System.out.println(obj.longestPalindrome(s));
        }
        public String longestPalindrome(String s) {
            int n = s.length();
            Boolean[][] dp = new Boolean[n][n];
            dp(s, 0, n - 1, dp, n);
            if(start != -1){
                return s.substring(start, maxLength + start);
            }
            return "";

        }
        private boolean dp(String s, int left, int right, Boolean[][] dp, int n) {

            if (dp[left][right] != null) return dp[left][right];

            if (s.charAt(left) == s.charAt(right)) {
                return true;
            }

            if (s.charAt(left) == s.charAt(right - 1) || s.charAt(left) == s.charAt(right - 2)) {
                return s.charAt(left) == s.charAt(right);
            }
            for (int i = 0; i < n; i++) {
                dp[left][right] = dp(s, left + i, right - 1, dp, n) && s.charAt(left + 1) == s.charAt(right - 1);
                if (dp[left][right] && right - left + 1 > maxLength) {
                    start = left;
                    maxLength = right - left;
                }
            }
            return dp[left][right];
        }
}
