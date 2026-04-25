public class Task1File2 {

    public static boolean isPalindrome(String s) {

        s = s.toLowerCase();
        StringBuilder cleaned = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(c);
            }
        }

        int l = 0, r = cleaned.length() - 1;

        while (l < r) {
            if (cleaned.charAt(l) != cleaned.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }

        return true;
    }
}