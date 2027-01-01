public class TypeConversion {

    public static void main(String[] args) {

        // 1. Implicit Conversion (Widening)
        int a = 25;
        double b = a;   // int -> double automatically
        System.out.println("Implicit Conversion (int to double): " + b);


        // 2. Explicit Conversion (Narrowing)
        double x = 10.75;
        int y = (int) x;   // double -> int using casting
        System.out.println("Explicit Conversion (double to int): " + y);


        // 3. int to float
        int num = 50;
        float f = num;    // automatic conversion
        System.out.println("int to float: " + f);


        // 4. float to int
        float temp = 45.67f;
        int t = (int) temp;
        System.out.println("float to int: " + t);


        // 5. char to int
        char ch = 'A';
        int ascii = ch;   // automatic conversion
        System.out.println("char to int (ASCII value): " + ascii);


        // 6. int to char
        int code = 66;
        char letter = (char) code;
        System.out.println("int to char: " + letter);


    }
}