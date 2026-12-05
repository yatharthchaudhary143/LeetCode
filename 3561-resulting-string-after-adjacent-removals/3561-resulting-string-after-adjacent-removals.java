class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!st.isEmpty() &&
                (Math.abs(st.peek() - ch) == 1 ||
                 Math.abs(st.peek() - ch) == 25)) {

                st.pop();
            }
            else {
                st.push(ch);
            }
        }

        StringBuilder str = new StringBuilder();

        while (!st.isEmpty()) {
            str.append(st.pop());
        }

        return str.reverse().toString();
    }
}