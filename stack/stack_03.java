package stack;

import java.util.Stack;
import java.util.Scanner;
class stack_03 {
    public static boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '(' || c == '{' || c == '['){
                st.push(c);
            }else{
                if(st.isEmpty()){
                    return false;
                }
                char ch = st.peek();
                if(ch == '(' && c == ')'||
                    ch == '{' && c == '}' ||
                    ch == '[' && c == ']'){
                        st.pop();
                }
                else{
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.print(isValid(s));
        sc.close();
    }
}
