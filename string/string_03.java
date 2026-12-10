package string;

class string_03 {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c >= 'A' && c <= 'Z'){
                char lower = Character.toLowerCase(c);
                sb.append(lower);
            }else if(c >= 'a' && c <= 'z'){
                sb.append(c);
            }else if(c >= '0' && c <= '9'){
                sb.append(c);
            }
        }
        s = sb.toString();
        int left = 0;
        int right = s.length()-1;
        while(left <= right){
            if(s.charAt(left) !=  s.charAt(right)){
                return false;
            }
            left++;
            right--;
            
        }
        return true;
    }
}
