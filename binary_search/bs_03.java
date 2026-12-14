package binary_search;

public class bs_03 {
    public static char nextGreatestLetter(char[] letters, char target) {
        int low = 0;
        int high = letters.length-1;
        char ch = letters[0];
        while(low <= high){
            int mid =  low+(high-low)/2;
            if(letters[mid] > target){
                ch = letters[mid];
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ch;
    }
    public static void main(String[] args) {
        char[] letters = {'c', 'f', 'j'};
        char target = 'c';
        System.out.print(nextGreatestLetter(letters, target));
    }
}
