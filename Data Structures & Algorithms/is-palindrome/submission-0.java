class Solution {
    public boolean isPalindrome(String s) {
        String a = "";
        String u = s.toLowerCase();

        //add all characters that we can to a new string
        for(int i = 0; i < s.length(); i++) {
            if(Character.isLetterOrDigit(s.charAt(i))) {
                a += u.charAt(i);
            }
        }

        int r = a.length() - 1;
        for(int l = 0; l < a.length()/2; l++) {
            if(l == r) {
                break;
            }

            if (a.charAt(l) != (a.charAt(r))) {
                return false;
            }
            r--;
        }

        return true;
    }
}
