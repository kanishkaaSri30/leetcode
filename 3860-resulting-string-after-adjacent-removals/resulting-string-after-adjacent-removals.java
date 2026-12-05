class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder st = new StringBuilder();
        st.append(s.charAt(0));

        for(int i = 1; i<n; i++)
        {
            char first = s.charAt(i);
            int d = st.length();
            if(d > 0)
            {
                char last = st.charAt(d-1);
                if((Math.abs(first-last) == 1) ||
                  (first == 'a' && last == 'z') ||
                  (first =='z' && last == 'a'))
                  {
                    st.deleteCharAt(d-1);
                    continue;
                }
            }
            st.append(first);
        }
        return st.toString();
    }
}