package Questions;

// https://leetcode.com/problems/resulting-string-after-adjacent-removals
public class ResultingStringAfterAdjacentRemovals {
    public static String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()){
            if (!st.isEmpty()){
                int diff = Math.abs(st.charAt(st.length() - 1) - ch);
                if (diff == 1 || diff == 25){
                    st.deleteCharAt(st.length()-1);
                    continue;
                }
            }
            st.append(ch);
        }

        return st.toString();
    }

    public static void main(String[] args) {
        String s1 = "abc";
        System.out.println(resultingString(s1));

        String s = "adcb";
        System.out.println(resultingString(s));

    }
}
