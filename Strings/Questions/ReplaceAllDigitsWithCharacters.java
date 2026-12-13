package Questions;

// https://leetcode.com/problems/replace-all-digits-with-characters
public class ReplaceAllDigitsWithCharacters {
    public static void main(String[] args) {
        String s = "a1b2c3d4e";
        System.out.println(replaceDigits(s));
    }

    public static String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(s);
        int n = s.length();
        for (int i=1; i<n; i+=2){
            char ch = (char) (sb.charAt(i-1) + (sb.charAt(i) - '0'));
            sb.setCharAt(i, ch);
        }

        return sb.toString();
    }
}
