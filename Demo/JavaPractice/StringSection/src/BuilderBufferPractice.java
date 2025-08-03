public class BuilderBufferPractice {
    public static void main(String[] args) {
        String str = "My String";
        StringBuilder sb = new StringBuilder(str);
        String outPut1 = sb.substring(3);
        System.out.println(outPut1);

        String outPut2 = sb.append(", new addded").toString();
        System.out.println(outPut2);

        String outPut3 = sb.reverse().toString();
        System.out.println(outPut3);
    }
}
