public class IncompatibleCasting {

    public static void main(String[] args) {

        // double to int
        double d = 15.78;
        int i = (int) d;
        System.out.println("Double to Int: " + i);

        // int to char
        int num = 97;
        char c = (char) num;
        System.out.println("Int to Char: " + c);

        // char to int
        char letter = 'B';
        int ascii = (int) letter;
        System.out.println("Char to Int: " + ascii);

        // float to int
        float f = 23.56f;
        int x = (int) f;
        System.out.println("Float to Int: " + x);

        // long to short
        long l = 150;
        short s = (short) l;
        System.out.println("Long to Short: " + s);

    }
}