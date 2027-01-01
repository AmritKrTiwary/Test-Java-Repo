import java.io.*;

public class InputFromKeyboard {
    public static void main(String[] args) throws IOException {

        System.out.print("Enter two characters: ");

        char c1 = (char) System.in.read();
        char c2 = (char) System.in.read();

        System.out.println("Characters entered: " + c1 + " " + c2);

    }
}

// Error shown , Cannot edit in read only editor