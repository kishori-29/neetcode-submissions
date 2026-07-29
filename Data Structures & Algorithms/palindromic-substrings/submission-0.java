class Solution {
  //abbcaa
    public int countSubstrings(String s) {
        int[] ans = new int[1];
        countSubStrHelper(0, s, ans);
        return ans[0];
    }

    // Check palindrome
    public boolean isPalindromic(String str){
        int m = str.length();
        for(int i = 0; i < m / 2; i++){
            if(str.charAt(i) != str.charAt(m - i - 1)){
                return false;
            }
        }
        return true;
    }

    // Recursive function
    public void countSubStrHelper(int idx, String s, int[] ans){

        if(idx == s.length()){
            return;
        }

        String temp = "";

        // Generate substrings starting from idx
        for(int i = idx; i < s.length(); i++){
            temp += s.charAt(i);

            if(isPalindromic(temp)){
                ans[0]++;
            }
        }

        // Move to next starting index
        countSubStrHelper(idx + 1, s, ans);
    }
}
