package stack;

import java.util.Stack;
public class stack_01 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.pop();
        st.push(10);
        st.peek();
        st.push(40);
        System.out.print(st);

    }
}
