class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!st.isEmpty()) {

                char top = st.peek();

                if (Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25) {
                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder result = new StringBuilder();

        while (!st.isEmpty()) {
            result.append(st.pop());
        }

        return result.reverse().toString();
    }
}