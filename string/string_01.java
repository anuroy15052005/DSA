package string;

public class string_01 {
    public static void main(String[] args) {
        String s1 = ("datascience");
        System.out.println(s1.length());
        System.out.println(s1.charAt(0));
        System.out.println(s1.charAt(s1.length()-1));
        System.out.println(s1.substring(0, 4));
        char[] ch = new char[s1.length()];
        for(int i = 0; i < ch.length; i++){
            ch[i]=s1.charAt(i);
        }
        for(int i = 0;  i < ch.length; i++){
            System.out.print(ch[i]+" ");
        }
    }
}
