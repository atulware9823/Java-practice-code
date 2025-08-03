public class SubString {
    public static void main(String[] args) {
        String org = "This is original string";
        String subString = org.substring(0,5);
        System.out.println(subString);
        String str = "Replace";
        String replacedStr = str.replaceFirst("e","*");
        System.out.println(replacedStr);
    }
}
