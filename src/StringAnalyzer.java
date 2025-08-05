public class StringAnalyzer {

    public String reverseSentence(String sentence) {
        StringBuilder sb = new StringBuilder(sentence);
        return sb.reverse().toString();
    }

    public void demonstrateMutability() {
        String str = "Hello";
        StringBuilder sb = new StringBuilder("Hello");
        StringBuffer sbuf = new StringBuffer("Hello");

        System.out.println("\n--- Mutability Demo ---");
        System.out.println("Original String: " + str);
        System.out.println("Original StringBuilder: " + sb);
        System.out.println("Original StringBuffer: " + sbuf);

        String newStr = str.replace('H', 'J');

        sb.setCharAt(0, 'J');
        sbuf.setCharAt(0, 'J');

        System.out.println("After modification:");
        System.out.println("String (immutable, original unchanged): " + str);
        System.out.println("String (immutable, new string): " + newStr);
        System.out.println("StringBuilder (mutable): " + sb);
        System.out.println("StringBuffer (mutable): " + sbuf);
    }

    public void sampleStringMethods() {
        String s1 = "HDFC Life";
        String s2 = "hdfc Life";

        System.out.println("\n--- String Methods Demo ---");
        System.out.println("charAt(0) of s1: " + s1.charAt(0));
        System.out.println("substring(0,4) of s1: " + s1.substring(0, 4));
        System.out.println("indexOf('L') in s1: " + s1.indexOf('L'));
        System.out.println("equals (\"HDFC\" equals \"hdfc\"): " + "HDFC".equals("hdfc"));
        System.out.println("compareTo (\"HDFC\" compareTo \"HDFC\"): " + "HDFC".compareTo("HDFC"));
    }
}
