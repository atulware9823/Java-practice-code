public class PalindromeString {
    public static void main(String[] args) {
        String str = "madam";
        StringBuilder stringBuilder = new StringBuilder(str);
        if(str.equals(stringBuilder.reverse().toString())){
            System.out.println("String is Palindrome");
        }
        else
            System.out.println("String is not palindrome");
    }

}
