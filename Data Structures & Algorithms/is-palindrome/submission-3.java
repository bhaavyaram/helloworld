class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().trim();
        System.out.println(s);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                sb.append(s.charAt(i));
            }
        }
        String newstr = sb.toString();
        System.out.println(newstr);
        int left = 0;
        int right = newstr.length() - 1;
        while (left <= right) {
            if (newstr.charAt(left) != newstr.charAt(right))
                return false;
            left++;
            right--;
        }
        return true;
    }
}
